package com.pova.app.core.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight

data class PovaTypeScale(
    val labelXs: TextStyle,
    val labelSm: TextStyle,
    val bodySm: TextStyle,
    val bodyMd: TextStyle,
    val bodyLg: TextStyle,
    val titleSm: TextStyle,
    val titleMd: TextStyle,
    val titleLg: TextStyle,
    val displaySm: TextStyle,
    val displayMd: TextStyle,
)

internal val LocalPovaTypeScale = staticCompositionLocalOf {
    PovaTypeScale(
        labelXs = TextStyle(fontSize = PovaTokens.Type.labelXs, lineHeight = PovaTokens.LineHeight.labelXs, fontWeight = FontWeight.Medium),
        labelSm = TextStyle(fontSize = PovaTokens.Type.labelSm, lineHeight = PovaTokens.LineHeight.labelSm, fontWeight = FontWeight.Medium),
        bodySm = TextStyle(fontSize = PovaTokens.Type.bodySm, lineHeight = PovaTokens.LineHeight.bodySm, fontWeight = FontWeight.Normal),
        bodyMd = TextStyle(fontSize = PovaTokens.Type.bodyMd, lineHeight = PovaTokens.LineHeight.bodyMd, fontWeight = FontWeight.Normal),
        bodyLg = TextStyle(fontSize = PovaTokens.Type.bodyLg, lineHeight = PovaTokens.LineHeight.bodyLg, fontWeight = FontWeight.Medium),
        titleSm = TextStyle(fontSize = PovaTokens.Type.titleSm, lineHeight = PovaTokens.LineHeight.titleSm, fontWeight = FontWeight.Bold),
        titleMd = TextStyle(fontSize = PovaTokens.Type.titleMd, lineHeight = PovaTokens.LineHeight.titleMd, fontWeight = FontWeight.Bold),
        titleLg = TextStyle(fontSize = PovaTokens.Type.titleLg, lineHeight = PovaTokens.LineHeight.titleLg, fontWeight = FontWeight.Bold),
        displaySm = TextStyle(fontSize = PovaTokens.Type.displaySm, lineHeight = PovaTokens.LineHeight.displaySm, fontWeight = FontWeight.ExtraBold),
        displayMd = TextStyle(fontSize = PovaTokens.Type.displayMd, lineHeight = PovaTokens.LineHeight.displayMd, fontWeight = FontWeight.ExtraBold),
    )
}

val MaterialTheme.nuvioTypeScale: PovaTypeScale
    @Composable
    get() = LocalPovaTypeScale.current
