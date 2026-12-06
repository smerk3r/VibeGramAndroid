package com.vibegram.android.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val VibeBackground = Color(0xFF090909)
val VibePanel = Color(0xFF171717)
val VibeRed = Color(0xFFE53935)
val VibeMuted = Color(0xFF929292)

@Composable
fun VibeGramTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = VibeRed,
            background = VibeBackground,
            surface = VibePanel,
            onPrimary = Color.White,
            onBackground = Color.White,
            onSurface = Color.White
        ),
        content = content
    )
}