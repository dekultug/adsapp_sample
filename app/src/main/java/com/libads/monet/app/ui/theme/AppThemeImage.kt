package com.libads.monet.app.ui.theme

import androidx.annotation.DrawableRes

@DrawableRes
fun themedRes(@DrawableRes light: Int, @DrawableRes dark: Int): Int =
    if (AppThemeState.isDark) dark else light
