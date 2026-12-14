begin;

create table public.pova_profiles (
    id uuid primary key default gen_random_uuid(),
    user_id uuid not null references auth.users(id) on delete cascade,
    profile_index integer not null check (profile_index between 1 and 6),
    name text not null check (length(btrim(name)) > 0),
    avatar_color_hex text not null default '#1E88E5',
    avatar_id text,
    avatar_url text,
    profile_background_id text,
    profile_background_url text,
    uses_primary_addons boolean not null default false,
    uses_primary_plugins boolean not null default false,
    created_at timestamptz not null default now(),
    updated_at timestamptz not null default now(),
    unique (user_id, profile_index)
);

alter table public.pova_profiles enable row level security;
revoke all on public.pova_profiles from public, anon, authenticated;
grant select, insert, update on public.pova_profiles to authenticated;

create policy "Read own profiles" on public.pova_profiles
    for select to authenticated using (user_id = (select auth.uid()));
create policy "Create own profiles" on public.pova_profiles
    for insert to authenticated with check (user_id = (select auth.uid()));
create policy "Update own profiles" on public.pova_profiles
    for update to authenticated using (user_id = (select auth.uid()))
    with check (user_id = (select auth.uid()));

create function public.sync_pull_profiles()
returns setof public.pova_profiles
language sql stable security invoker set search_path = ''
as $$
    select *
    from public.pova_profiles
    where user_id = (select auth.uid())
    order by profile_index;
$$;

create function public.sync_push_profiles(
    p_client_max_profiles integer,
    p_profiles jsonb,
    p_origin_client_id text
)
returns void
language plpgsql security invoker set search_path = ''
as $$
declare
    owner_id uuid := auth.uid();
begin
    if owner_id is null then
        raise exception 'Sign in to save profiles' using errcode = '42501';
    end if;
    if jsonb_typeof(p_profiles) is distinct from 'array' then
        raise exception 'Profiles must be an array' using errcode = '22023';
    end if;
    if jsonb_array_length(p_profiles) > 6 then
        raise exception 'At most six profiles are allowed' using errcode = '22023';
    end if;

    insert into public.pova_profiles (
        user_id, profile_index, name, avatar_color_hex, avatar_id, avatar_url,
        profile_background_id, profile_background_url, uses_primary_addons, uses_primary_plugins
    )
    select owner_id, p.profile_index, btrim(p.name), coalesce(p.avatar_color_hex, '#1E88E5'),
           p.avatar_id, p.avatar_url, p.profile_background_id, p.profile_background_url,
           coalesce(p.uses_primary_addons, false), coalesce(p.uses_primary_plugins, false)
    from jsonb_to_recordset(p_profiles) as p(
        profile_index integer, name text, avatar_color_hex text, avatar_id text, avatar_url text,
        profile_background_id text, profile_background_url text,
        uses_primary_addons boolean, uses_primary_plugins boolean
    )
    order by p.profile_index
    on conflict (user_id, profile_index) do update set
        name = excluded.name,
        avatar_color_hex = excluded.avatar_color_hex,
        avatar_id = excluded.avatar_id,
        avatar_url = excluded.avatar_url,
        profile_background_id = excluded.profile_background_id,
        profile_background_url = excluded.profile_background_url,
        uses_primary_addons = excluded.uses_primary_addons,
        uses_primary_plugins = excluded.uses_primary_plugins,
        updated_at = now();
end;
$$;

revoke execute on function public.sync_pull_profiles() from public, anon;
revoke execute on function public.sync_push_profiles(integer, jsonb, text) from public, anon;
grant execute on function public.sync_pull_profiles() to authenticated;
grant execute on function public.sync_push_profiles(integer, jsonb, text) to authenticated;

notify pgrst, 'reload schema';
commit;
