package com.pova.app.features.settings

import pova.composeapp.generated.resources.Res
import pova.composeapp.generated.resources.settings_nav_bar_style_adaptive
import pova.composeapp.generated.resources.settings_nav_bar_style_expanded
import pova.composeapp.generated.resources.settings_nav_bar_style_compact
import pova.composeapp.generated.resources.settings_nav_bar_style_classic
import org.jetbrains.compose.resources.StringResource

enum class NavBarStyle(
    val key: String,
    val labelRes: StringResource,
) {
    ADAPTIVE("adaptive", Res.string.settings_nav_bar_style_adaptive),
    EXPANDED("expanded", Res.string.settings_nav_bar_style_expanded),
    COMPACT("compact", Res.string.settings_nav_bar_style_compact),
    CLASSIC("classic", Res.string.settings_nav_bar_style_classic),
    ;

    companion object {
        fun fromKey(key: String?): NavBarStyle =
            entries.firstOrNull { it.key.equals(key, ignoreCase = true) } ?: ADAPTIVE
    }
}
