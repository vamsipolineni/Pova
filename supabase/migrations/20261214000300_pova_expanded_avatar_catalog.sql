begin;

-- Avatar artwork and terms: https://www.dicebear.com/licenses/
-- Bears, Cats, Dogs and Critters by DiceBear, Notionists by Zoish,
-- and Bottts by Pablo Stanley. Seeds are fixed catalog labels.
create or replace function public.get_avatar_catalog()
returns table(
    id text, display_name text, storage_path text, category text,
    sort_order integer, is_active boolean, bg_color text
)
language sql stable security invoker set search_path = ''
as $$
    select 'pova-' || style, label,
        'https://raw.githubusercontent.com/vamsipolineni/Pova/fdae5c831bc960adf0198bda0802221ec697ace3/composeApp/src/commonMain/composeResources/drawable/app_icon_' || style || '.png',
        'pova'::text, position as sort_order, true, color
    from (values
        ('original', 'Original', 1, '#A51E3D'),
        ('arctic_blue', 'Arctic Blue', 2, '#245E96'),
        ('emerald', 'Emerald', 3, '#156D55'),
        ('rose_gold', 'Rose Gold', 4, '#9B5973'),
        ('copper', 'Copper', 5, '#97512F'),
        ('graphite', 'Graphite', 6, '#44464E')
    ) as icons(style, label, position, color)
    union all
    select 'pova-avatar-' || style || '-' || seed, label,
        'https://api.dicebear.com/11.x/' || style || '/png?size=128&seed=pova-' || seed,
        category, position, true, null::text
    from (values
        ('bears', 'maple', 'Maple Bear', 'animals', 11),
        ('bears', 'honey', 'Honey Bear', 'animals', 12),
        ('bears', 'cedar', 'Cedar Bear', 'animals', 13),
        ('bears', 'clover', 'Clover Bear', 'animals', 14),
        ('bears', 'mocha', 'Mocha Bear', 'animals', 15),
        ('cats', 'pepper', 'Pepper Cat', 'animals', 21),
        ('cats', 'miso', 'Miso Cat', 'animals', 22),
        ('cats', 'olive', 'Olive Cat', 'animals', 23),
        ('cats', 'mango', 'Mango Cat', 'animals', 24),
        ('cats', 'sage', 'Sage Cat', 'animals', 25),
        ('dogs', 'scout', 'Scout', 'animals', 31),
        ('dogs', 'biscuit', 'Biscuit', 'animals', 32),
        ('dogs', 'waffle', 'Waffle', 'animals', 33),
        ('dogs', 'sunny', 'Sunny', 'animals', 34),
        ('dogs', 'basil', 'Basil', 'animals', 35),
        ('critters', 'fern', 'Fern', 'animals', 41),
        ('critters', 'ember', 'Ember', 'animals', 42),
        ('critters', 'pebble', 'Pebble', 'animals', 43),
        ('critters', 'poppy', 'Poppy', 'animals', 44),
        ('critters', 'hazel', 'Hazel', 'animals', 45),
        ('notionists', 'avery', 'Avery', 'portraits', 51),
        ('notionists', 'jules', 'Jules', 'portraits', 52),
        ('notionists', 'kai', 'Kai', 'portraits', 53),
        ('notionists', 'mira', 'Mira', 'portraits', 54),
        ('notionists', 'ren', 'Ren', 'portraits', 55),
        ('bottts', 'orbit', 'Orbit', 'robots', 61),
        ('bottts', 'pixel', 'Pixel', 'robots', 62),
        ('bottts', 'nova', 'Nova', 'robots', 63),
        ('bottts', 'spark', 'Spark', 'robots', 64),
        ('bottts', 'gyro', 'Gyro', 'robots', 65)
    ) as avatars(style, seed, label, category, position)
    order by sort_order;
$$;

notify pgrst, 'reload schema';
commit;
