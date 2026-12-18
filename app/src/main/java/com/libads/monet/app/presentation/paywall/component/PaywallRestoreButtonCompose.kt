package com.libads.monet.app.presentation.paywall.component

import androidx.compose.foundation.background
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.safeClick

private val BUTTON_HEIGHT = 32.dp
private const val BUTTON_BG_ALPHA = 0.85f
private const val BUTTON_BG_ALPHA_DARK = 0.45f

@Preview
@Composable
fun PaywallRestoreButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(BUTTON_HEIGHT)
            .background(color = if (AppTheme.colors.isDark) Color.Black.copy(alpha = BUTTON_BG_ALPHA_DARK) else Color.White.copy(alpha = BUTTON_BG_ALPHA), shape = CircleShape)
            .safeClick(shape = CircleShape) { onClick() }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.paywall_restore),
            style = MaterialTheme.typography.bodySmall.copy(
                color = AppTheme.colors.textPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}
