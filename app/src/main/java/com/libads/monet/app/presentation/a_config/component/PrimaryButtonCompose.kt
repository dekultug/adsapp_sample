package com.libads.monet.app.presentation.a_config.component

import androidx.annotation.StringRes
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.Color7157D9

private val BUTTON_SHAPE = RoundedCornerShape(12.dp)

@Preview
@Composable
fun PrimaryButton(
    @StringRes textRes: Int = R.string.welcome_next,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onClick: () -> Unit = {}
) {
    val background by animateColorAsState(
        targetValue = if (enabled) Color7157D9 else AppTheme.colors.buttonDisabled,
        label = "primary_button_background"
    )

    Text(
        text = stringResource(textRes),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodySmall.copy(
            color = if (enabled) Color.White else Color.White.copy(alpha = 0.5f),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        ),
        modifier = modifier
            .background(color = background, shape = BUTTON_SHAPE)
            .then(if (enabled) Modifier.safeClick(shape = BUTTON_SHAPE) { onClick() } else Modifier)
            .padding(horizontal = 12.dp, vertical = 12.dp)
    )
}
