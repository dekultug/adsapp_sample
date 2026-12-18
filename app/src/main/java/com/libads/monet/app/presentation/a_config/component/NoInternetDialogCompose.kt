package com.libads.monet.app.presentation.a_config.component

import androidx.compose.foundation.layout.Arrangement
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.appCardStyle

private val ICON_SIZE = 64.dp

@Preview
@Composable
fun NoInternetDialog(onOpenWifiSettings: () -> Unit = {}) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .appCardStyle(shape = RoundedCornerShape(24.dp), padding = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ImageResource(
                imageVector = ImageVector.vectorResource(R.drawable.ic_wifi_off),
                modifier = Modifier.size(ICON_SIZE)
            )
            Text(
                text = stringResource(R.string.no_internet_title),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium.copy(color = AppTheme.colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            )
            Text(
                text = stringResource(R.string.no_internet_message),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelLarge.copy(color = AppTheme.colors.textSecondary, fontSize = 14.sp, lineHeight = 20.sp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            PrimaryButton(
                textRes = R.string.no_internet_ok,
                onClick = onOpenWifiSettings,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
