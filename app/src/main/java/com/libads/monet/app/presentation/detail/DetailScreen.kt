package com.libads.monet.app.presentation.detail

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.libads.monet.app.R
import com.libads.monet.app.ads.NativeAd
import com.libads.monet.app.presentation.a_config.component.BannerBottomBar
import com.libads.monet.app.presentation.uninstall.component.BackButton
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.flow.core.MonetFlow
import com.libads.monet.flow.nav.Screen
import com.libads.monet.flow.nav.buildRoute
import com.libads.monet.flow.nav.popOr
import com.libads.monet.kit.compose.NativeAdHelperView
import com.libads.monet.kit.compose.rememberNativeAdHelper

@Composable
fun DetailScreen(navController: NavController, title: String? = null) {
    val colors = AppTheme.colors
    val nativeHelper = rememberNativeAdHelper(NativeAd.INAPP)
    DisposableEffect(nativeHelper) { onDispose { nativeHelper?.destroy() } }
    val back = { navController.popOr(Screen.HomeScreen.buildRoute()) }
    BackHandler { back() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
    ) {
        BackButton(onClick = back, modifier = Modifier.padding(start = 8.dp, top = 8.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title ?: stringResource(R.string.sample_detail_title),
                style = MaterialTheme.typography.titleLarge.copy(color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            )
            Text(
                text = stringResource(R.string.sample_detail_body),
                style = MaterialTheme.typography.bodyMedium.copy(color = colors.textSecondary)
            )
            nativeHelper?.let { NativeAdHelperView(it) }
        }
        BannerBottomBar(showBanner = !MonetFlow.isPremium)
    }
}
