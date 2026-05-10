package com.example.game2048.ui.theme

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = AccentColor,
    secondary = Color(0xFF444444),
    tertiary = Color(0xFFBBADA0),
    background = MenuBackground,
    surface = BoardBackground,
    onBackground = TextColor,
    onSurface = TextColor
)

@Composable
fun Game2048Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
