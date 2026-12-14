package com.pova.app.features.profiles

// Artwork credits and terms: https://www.dicebear.com/licenses/
internal val povaAvatarCatalog = listOf(
    avatar("bears", "maple", "Maple Bear", "animals", 11),
    avatar("bears", "honey", "Honey Bear", "animals", 12),
    avatar("bears", "cedar", "Cedar Bear", "animals", 13),
    avatar("bears", "clover", "Clover Bear", "animals", 14),
    avatar("bears", "mocha", "Mocha Bear", "animals", 15),
    avatar("cats", "pepper", "Pepper Cat", "animals", 21),
    avatar("cats", "miso", "Miso Cat", "animals", 22),
    avatar("cats", "olive", "Olive Cat", "animals", 23),
    avatar("cats", "mango", "Mango Cat", "animals", 24),
    avatar("cats", "sage", "Sage Cat", "animals", 25),
    avatar("dogs", "scout", "Scout", "animals", 31),
    avatar("dogs", "biscuit", "Biscuit", "animals", 32),
    avatar("dogs", "waffle", "Waffle", "animals", 33),
    avatar("dogs", "sunny", "Sunny", "animals", 34),
    avatar("dogs", "basil", "Basil", "animals", 35),
    avatar("critters", "fern", "Fern", "animals", 41),
    avatar("critters", "ember", "Ember", "animals", 42),
    avatar("critters", "pebble", "Pebble", "animals", 43),
    avatar("critters", "poppy", "Poppy", "animals", 44),
    avatar("critters", "hazel", "Hazel", "animals", 45),
    avatar("notionists", "avery", "Avery", "portraits", 51),
    avatar("notionists", "jules", "Jules", "portraits", 52),
    avatar("notionists", "kai", "Kai", "portraits", 53),
    avatar("notionists", "mira", "Mira", "portraits", 54),
    avatar("notionists", "ren", "Ren", "portraits", 55),
    avatar("bottts", "orbit", "Orbit", "robots", 61),
    avatar("bottts", "pixel", "Pixel", "robots", 62),
    avatar("bottts", "nova", "Nova", "robots", 63),
    avatar("bottts", "spark", "Spark", "robots", 64),
    avatar("bottts", "gyro", "Gyro", "robots", 65),
)

private fun avatar(style: String, seed: String, label: String, category: String, sortOrder: Int) =
    AvatarCatalogItem(
        id = "pova-avatar-$style-$seed",
        displayName = label,
        storagePath = "https://api.dicebear.com/11.x/$style/png?size=128&seed=pova-$seed",
        category = category,
        sortOrder = sortOrder,
    )
