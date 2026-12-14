begin;

create function public.get_avatar_catalog()
returns table(
    id text, display_name text, storage_path text, category text,
    sort_order integer, is_active boolean, bg_color text
)
language sql stable security invoker set search_path = ''
as $$
    select 'pova-' || style, label,
        'https://raw.githubusercontent.com/vamsipolineni/Pova/fdae5c831bc960adf0198bda0802221ec697ace3/composeApp/src/commonMain/composeResources/drawable/app_icon_' || style || '.png',
        'pova'::text, sort_order, true, color
    from (values
        ('original', 'Original', 1, '#A51E3D'),
        ('arctic_blue', 'Arctic Blue', 2, '#245E96'),
        ('emerald', 'Emerald', 3, '#156D55'),
        ('rose_gold', 'Rose Gold', 4, '#9B5973'),
        ('copper', 'Copper', 5, '#97512F'),
        ('graphite', 'Graphite', 6, '#44464E')
    ) as icons(style, label, sort_order, color)
    order by sort_order;
$$;

revoke execute on function public.get_avatar_catalog() from public;
grant execute on function public.get_avatar_catalog() to anon, authenticated;
notify pgrst, 'reload schema';
commit;
