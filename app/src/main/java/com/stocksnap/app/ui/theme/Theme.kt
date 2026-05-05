package com.stocksnap.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors: ColorScheme = lightColorScheme(
    primary = StockBlue,
    secondary = StockGreen,
    background = StockBackground,
    surface = StockSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = StockText,
    onSurface = StockText,
    outline = StockLine
)

@Composable
fun StockSnapTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = StockTypography,
        content = content
    )
}
