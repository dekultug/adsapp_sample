package com.libads.monet.app.presentation.paywall.component

import androidx.annotation.StringRes
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.safeClick

private const val DOT = "•"

@Preview(showBackground = true)
@Composable
fun PaywallFooter(
    modifier: Modifier = Modifier,
    onTermsClick: () -> Unit = {},
    onPrivacyClick: () -> Unit = {}
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FooterLink(R.string.paywall_terms, onTermsClick)
        FooterDot()
        FooterLink(R.string.paywall_privacy, onPrivacyClick)
    }
}

@Composable
private fun FooterLink(@StringRes textRes: Int, onClick: () -> Unit) {
    Text(
        text = stringResource(textRes),
        style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontSize = 12.sp),
        modifier = Modifier
            .safeClick { onClick() }
            .padding(horizontal = 4.dp, vertical = 6.dp)
    )
}

@Composable
private fun FooterDot() {
    Text(text = DOT, style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontSize = 12.sp))
}
