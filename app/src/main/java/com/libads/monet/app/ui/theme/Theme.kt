package com.libads.monet.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color7157D9,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    background = LightAppColors.background,
    surface = LightAppColors.surface,
    onSurface = LightAppColors.textPrimary,
    onSurfaceVariant = LightAppColors.textSecondary,
    outline = LightAppColors.outline,
)

private val DarkColorScheme = darkColorScheme(
    primary = Color7157D9,
    onPrimary = Color.White,
    secondary = ColorB8A8F0,
    tertiary = Pink40,
    background = DarkAppColors.background,
    onBackground = DarkAppColors.textPrimary,
    surface = DarkAppColors.surface,
    onSurface = DarkAppColors.textPrimary,
    surfaceVariant = DarkAppColors.surfaceVariant,
    onSurfaceVariant = DarkAppColors.textSecondary,
    surfaceContainerHigh = DarkAppColors.surface,
    surfaceContainerHighest = DarkAppColors.surfaceVariant,
    outline = DarkAppColors.outline,
)

@Composable
fun LibsAdsMonetTheme(
    darkTheme: Boolean = AppThemeState.isDark,
    content: @Composable () -> Unit
) {
    val appColors = if (darkTheme) DarkAppColors else LightAppColors
    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
            typography = Typography,
            content = content
        )
    }
}
