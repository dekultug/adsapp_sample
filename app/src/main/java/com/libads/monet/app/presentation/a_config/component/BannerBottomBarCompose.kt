package com.libads.monet.app.presentation.a_config.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.libads.monet.app.ads.BannerAd
import com.libads.monet.kit.compose.BannerAdView

@Composable
fun BannerBottomBar(
    modifier: Modifier = Modifier,
    showBanner: Boolean = false,
    content: @Composable () -> Unit = {},
) {
    Column(
        modifier
            .fillMaxWidth()
            .navigationBarsPadding()
    ) {
        content()
        if (showBanner) {
            BannerAdView(placement = BannerAd.IN_APP, modifier = Modifier.fillMaxWidth())
        }
    }
}
