package com.libads.monet.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val chip: Color,
    val itemBackground: Color,
    val itemSelected: Color,
    val inputBackground: Color,
    val outline: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val textHint: Color,
    val accent: Color,
    val checkboxBorder: Color,
    val radioBorder: Color,
    val radioFill: Color,
    val buttonDisabled: Color,
    val progressTrack: Color,
    val glassShadow: Color,
)

val LightAppColors = AppColors(
    isDark = false,
    background = Color.White,
    surface = Color.White,
    surfaceVariant = ColorF7F5FD,
    chip = ColorE7E2FA,
    itemBackground = ColorF7F8FA,
    itemSelected = Color7157D9.copy(alpha = 0.2f),
    inputBackground = ColorF3F3F6,
    outline = ColorE6E1F7,
    textPrimary = Color24213F,
    textSecondary = Color6F6A7C,
    textTertiary = ColorA6A3B0,
    textHint = ColorAEA8BE,
    accent = Color7157D9,
    checkboxBorder = Color777B85,
    radioBorder = ColorB9B6C3,
    radioFill = Color.Transparent,
    buttonDisabled = Color7157D9.copy(alpha = 0.15f),
    progressTrack = Color7157D9.copy(alpha = 0.15f),
    glassShadow = Color7157D9.copy(alpha = 0.12f),
)

val DarkAppColors = AppColors(
    isDark = true,
    background = Color100D21,
    surface = Color1D1836,
    surfaceVariant = Color25213B,
    chip = Color3A3459,
    itemBackground = Color1D1836,
    itemSelected = Color25213B,
    inputBackground = Color1D1836,
    outline = Color3A3459,
    textPrimary = ColorF3F0FB,
    textSecondary = ColorB6B0C9,
    textTertiary = Color8D879F,
    textHint = Color9C96AD,
    accent = ColorA593FF,
    checkboxBorder = Color8D879F,
    radioBorder = Color.White,
    radioFill = Color.White,
    buttonDisabled = Color25213B,
    progressTrack = ColorEAE4F3,
    glassShadow = Color.Black.copy(alpha = 0.40f),
)

val LocalAppColors = staticCompositionLocalOf { LightAppColors }
