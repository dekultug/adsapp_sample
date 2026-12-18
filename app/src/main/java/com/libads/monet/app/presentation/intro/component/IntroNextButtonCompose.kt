package com.libads.monet.app.presentation.intro.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.AppTheme

private val BUTTON_SHAPE = RoundedCornerShape(50)
private const val FILL_ALPHA = 0.12f

@Preview
@Composable
fun IntroNextButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val colors = AppTheme.colors
    Row(
        modifier = modifier
            .background(color = colors.accent.copy(alpha = FILL_ALPHA), shape = BUTTON_SHAPE)
            .border(width = 1.dp, color = colors.accent, shape = BUTTON_SHAPE)
            .safeClick(shape = BUTTON_SHAPE) { onClick() }
            .padding(start = 20.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.welcome_next),
            maxLines = 1,
            style = MaterialTheme.typography.titleMedium.copy(
                color = colors.textPrimary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        )
        ImageResource(
            imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_right),
            colorFilter = ColorFilter.tint(colors.textPrimary),
            modifier = Modifier
                .padding(start = 6.dp)
                .size(16.dp)
        )
    }
}
