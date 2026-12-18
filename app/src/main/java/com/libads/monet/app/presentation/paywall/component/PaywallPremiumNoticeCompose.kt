package com.libads.monet.app.presentation.paywall.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.TopSuccess
import kotlinx.coroutines.delay

private const val NOTICE_VISIBLE_MS = 3_000L

@Composable
fun PaywallPremiumNotice(noticeId: Long?, modifier: Modifier = Modifier) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(noticeId) {
        if (noticeId == null) return@LaunchedEffect
        visible = true
        delay(NOTICE_VISIBLE_MS)
        visible = false
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + slideInVertically { -it },
        exit = fadeOut() + slideOutVertically { -it },
        modifier = modifier
    ) {
        TopSuccess(
            modifier = Modifier.fillMaxWidth(),
            label = stringResource(R.string.paywall_already_premium)
        )
    }
}
