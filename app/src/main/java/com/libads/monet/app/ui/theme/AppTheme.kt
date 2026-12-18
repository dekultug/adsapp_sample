package com.libads.monet.app.ui.theme

object AppTheme {
    val colors: AppColors get() = if (AppThemeState.isDark) DarkAppColors else LightAppColors
}
