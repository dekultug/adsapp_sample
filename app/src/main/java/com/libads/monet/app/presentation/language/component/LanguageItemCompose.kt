package com.libads.monet.app.presentation.language.component

import androidx.compose.foundation.background
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.presentation.a_config.component.PlayAnimationCompose
import com.libads.monet.flow.language.FlowLanguage
import com.libads.monet.flow.language.FlowLanguages
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.Color7157D9

private const val DISABLED_ALPHA = 0.4f
private val HINT_SIZE = 56.dp
private val RADIO_SIZE = 20.dp
private val RADIO_DOT_SIZE = 10.dp

@Preview(showBackground = true)
@Composable
fun LanguageItemCompose(
    language: FlowLanguage = FlowLanguages.EN,
    isSelected: Boolean = false,
    isRecommended: Boolean = true,
    enabled: Boolean = true,
    showClickHint: Boolean = true,
    onClick: () -> Unit = {}
) {
    val colors = AppTheme.colors
    val shape = RoundedCornerShape(12.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .alpha(if (enabled) 1f else DISABLED_ALPHA)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(
                    color = if (isSelected) colors.itemSelected else colors.itemBackground,
                    shape = shape
                )
                .border(
                    width = 1.dp,
                    color = if (isSelected) Color7157D9 else Color.Transparent,
                    shape = shape
                )
                .then(if (enabled) Modifier.safeClick { onClick() } else Modifier)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ImageResource(
                resId = language.flag,
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = language.nativeName,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodySmall.copy(
                    color = colors.textPrimary,
                    fontSize = 16.sp
                )
            )

            if (isRecommended) {
                Text(
                    text = stringResource(R.string.language_recommend),
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .background(color = Color7157D9, shape = RoundedCornerShape(50))
                        .padding(horizontal = 8.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color.White,
                        fontSize = 11.sp
                    )
                )
            }

            if (colors.isDark) {
                Spacer(modifier = Modifier.width(12.dp))
                RadioMark(isSelected = isSelected)
            }
        }

        if (showClickHint) {
            PlayAnimationCompose(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 86.dp)
                    .requiredSize(HINT_SIZE),
                file = R.raw.click
            )
        }
    }
}

@Composable
private fun RadioMark(isSelected: Boolean) {
    val color = if (isSelected) Color7157D9 else AppTheme.colors.checkboxBorder
    Box(
        modifier = Modifier
            .size(RADIO_SIZE)
            .border(width = 1.5.dp, color = color, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(RADIO_DOT_SIZE)
                    .background(color = color, shape = CircleShape)
            )
        }
    }
}
