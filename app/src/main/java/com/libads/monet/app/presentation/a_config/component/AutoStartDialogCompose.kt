package com.libads.monet.app.presentation.a_config.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.graphics.drawable.toBitmap
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.appCardStyle
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.AppTheme

private val APP_ICON_SIZE = 72.dp
private val APP_ICON_SHAPE = RoundedCornerShape(18.dp)

@Composable
fun AutoStartDialog(
    onAllow: () -> Unit,
    onLater: () -> Unit
) {
    val context = LocalContext.current
    val appIcon = remember(context) {
        BitmapPainter(context.packageManager.getApplicationIcon(context.packageName).toBitmap().asImageBitmap())
    }

    Dialog(
        onDismissRequest = onLater,
        properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .appCardStyle(shape = RoundedCornerShape(24.dp), padding = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ImageResource(
                painter = appIcon,
                modifier = Modifier
                    .size(APP_ICON_SIZE)
                    .clip(APP_ICON_SHAPE)
            )
            Text(
                text = stringResource(R.string.auto_start_title),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = AppTheme.colors.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            )
            Text(
                text = stringResource(R.string.auto_start_message),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelLarge.copy(
                    color = AppTheme.colors.textSecondary,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            PrimaryButton(
                textRes = R.string.auto_start_allow,
                onClick = onAllow,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = stringResource(R.string.auto_start_later),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = AppTheme.colors.textSecondary,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .safeClick { onLater() }
                    .padding(vertical = 8.dp)
            )
        }
    }
}
