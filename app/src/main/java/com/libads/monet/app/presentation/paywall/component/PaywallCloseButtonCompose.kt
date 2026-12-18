package com.libads.monet.app.presentation.paywall.component

import androidx.compose.animation.AnimatedVisibility
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick

private val BUTTON_SIZE = 32.dp
private const val BUTTON_BG_ALPHA = 0.85f
private const val BUTTON_BG_ALPHA_DARK = 0.45f

@Preview
@Composable
fun PaywallCloseButton(
    visible: Boolean = true,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    AnimatedVisibility(visible = visible, enter = fadeIn(), exit = fadeOut(), modifier = modifier) {
        Box(
            modifier = Modifier
                .size(BUTTON_SIZE)
                .background(color = if (AppTheme.colors.isDark) Color.Black.copy(alpha = BUTTON_BG_ALPHA_DARK) else Color.White.copy(alpha = BUTTON_BG_ALPHA), shape = CircleShape)
                .safeClick(shape = CircleShape) { onClick() },
            contentAlignment = Alignment.Center
        ) {
            ImageResource(
                imageVector = ImageVector.vectorResource(R.drawable.ic_close),
                colorFilter = ColorFilter.tint(AppTheme.colors.textPrimary),
                modifier = Modifier.padding(7.dp)
            )
        }
    }
}
