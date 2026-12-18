package com.libads.monet.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R

private val typographyDefault = Typography()
val appFont = FontFamily(
    Font(R.font.dmsans_bold, weight = FontWeight.Bold),
    Font(R.font.dmsans_semibold, weight = FontWeight.SemiBold),
    Font(R.font.dmsans_medium, weight = FontWeight.Medium),
    Font(R.font.dmsans_regular, weight = FontWeight.Normal),
)
val Typography = Typography(
    titleLarge = typographyDefault.titleLarge.copy(
        fontFamily = appFont,
        fontWeight = FontWeight.Bold,
        color = Color.Black,
        fontSize = 26.sp
    ),
    titleMedium = typographyDefault.titleMedium.copy(
        fontFamily = appFont,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    ),
    titleSmall = typographyDefault.titleSmall.copy(
        fontFamily = appFont,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    bodyLarge = typographyDefault.bodyLarge.copy(
        fontFamily = appFont,
        color = Color.Black,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp
    ),
    bodyMedium = typographyDefault.bodyMedium.copy(
        fontFamily = appFont,
        fontWeight = FontWeight.Medium,
        color = Color.Black,
        fontSize = 18.sp
    ),
    bodySmall = typographyDefault.bodySmall.copy(
        fontFamily = appFont,
        fontWeight = FontWeight.Medium,
        color = Color.Black,
        fontSize = 16.sp
    ),
    labelLarge = typographyDefault.labelLarge.copy(
        fontFamily = appFont,
        color = Color.Black,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelMedium = typographyDefault.labelMedium.copy(
        fontFamily = appFont,
        fontWeight = FontWeight.Normal,
        color = Color.Black,
        fontSize = 12.sp

    ),
    labelSmall = typographyDefault.labelSmall.copy(
        fontFamily = appFont,
        color = Color.Black,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp
    ),
)
