package com.libads.monet.app.presentation.language.component

import androidx.annotation.StringRes
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.safeClick

@Preview(showBackground = true)
@Composable
fun LanguageTopBar(
    modifier: Modifier = Modifier,
    showBack: Boolean = false,
    @StringRes descriptionRes: Int = R.string.language_preparing,
    onBack: () -> Unit = {},
    action: @Composable () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showBack) {
            ImageResource(
                imageVector = ImageVector.vectorResource(R.drawable.ic_direct_left),
                colorFilter = ColorFilter.tint(color = AppTheme.colors.textPrimary),
                modifier = Modifier
                    .padding(12.dp)
                    .safeClick { onBack() }
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = stringResource(R.string.language_title),
                style = MaterialTheme.typography.titleSmall.copy(
                    color = AppTheme.colors.textPrimary,
                    fontSize = 18.sp
                )
            )
            Crossfade(targetState = descriptionRes, label = "language_description") { res ->
                Text(
                    text = stringResource(res),
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = AppTheme.colors.textSecondary,
                        fontSize = 13.sp
                    )
                )
            }
        }

        action()
    }
}
