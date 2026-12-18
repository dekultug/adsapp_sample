package com.libads.monet.app.presentation.home

import android.widget.Toast
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.libads.monet.app.BuildConfig
import com.libads.monet.app.R
import com.libads.monet.app.ads.InterAd
import com.libads.monet.app.ads.NativeAd
import com.libads.monet.app.ads.RewardAd
import com.libads.monet.flow.common.autostart.BackgroundReliabilityHelper
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.flow.common.extension.context.findActivity
import com.libads.monet.app.presentation.a_config.component.AutoStartDialog
import com.libads.monet.app.presentation.a_config.component.BannerBottomBar
import com.libads.monet.app.presentation.a_config.route.AppScreen
import com.libads.monet.app.presentation.home.model.HomeEffect
import com.libads.monet.app.presentation.home.model.HomeIntent
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.flow.nav.PaywallSource
import com.libads.monet.flow.nav.Screen
import com.libads.monet.flow.nav.buildRoute
import com.libads.monet.flow.ui.MonetFlowActivity
import com.libads.monet.kit.callback.RewardShowCallback
import com.libads.monet.kit.callback.SkipReason
import com.libads.monet.kit.compose.NativeAdHelperView
import com.libads.monet.kit.compose.rememberNativeAdHelper
import com.libads.monet.kit.manager.InterstitialAdManager
import com.libads.monet.kit.manager.NativeAdManager
import com.libads.monet.kit.manager.RewardAdManager
import com.libads.monet.kit.manager.showWithNativeFull
import com.libads.monetbuild.ump.ConsentManager

private val CARD_SHAPE = RoundedCornerShape(14.dp)
private val STATUS_ON = androidx.compose.ui.graphics.Color(0xFF2E7D32)
private val STATUS_OFF = androidx.compose.ui.graphics.Color(0xFFC62828)

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = context.findActivity()
    val colors = AppTheme.colors

    LaunchedEffect(Unit) {
        activity?.let {
            InterstitialAdManager.preload(it, InterAd.IN_APP)
            RewardAdManager.preload(it, RewardAd.IN_APP)
        }
        NativeAdManager.preload(activity, NativeAd.FULL_ALL)
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeEffect.OpenAutoStartSettings -> BackgroundReliabilityHelper.openAutoStartSettings(context)
                is HomeEffect.Toast -> Toast.makeText(context, context.getString(effect.message, *effect.args.toTypedArray()), Toast.LENGTH_SHORT).show()
            }
        }
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { viewModel.onIntent(HomeIntent.Refresh) }

    val nativeHelper = rememberNativeAdHelper(NativeAd.INAPP)
    DisposableEffect(nativeHelper) { onDispose { nativeHelper?.destroy() } }

    fun toast(@StringRes res: Int, vararg args: Any) = Toast.makeText(context, context.getString(res, *args), Toast.LENGTH_SHORT).show()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(R.string.sample_home_title),
                style = MaterialTheme.typography.titleLarge.copy(color = colors.textPrimary, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            )

            state.shortcut?.let {
                Text(stringResource(R.string.sample_opened_from_shortcut, it), color = Color7157D9)
            }

            SectionTitle(R.string.sample_section_info)
            InfoRow(R.string.sample_license, state.licenseText)
            InfoRow(R.string.sample_premium, stringResource(if (state.isPremium) R.string.sample_yes else R.string.sample_no))
            InfoRow(R.string.sample_ads_allowed, stringResource(if (state.adsAllowed) R.string.sample_yes else R.string.sample_no))
            if (state.blockReasons.isNotEmpty()) InfoRow(R.string.sample_block_reasons, state.blockReasons)
            InfoRow(R.string.sample_language, state.languageCode)
            if (BuildConfig.DEBUG) {
                ActionCard(R.string.sample_ads_debug) { navController.navigate(Screen.AdsDebugScreen.buildRoute()) }
            }

            SectionTitle(R.string.sample_section_ads)
            ActionCard(R.string.sample_show_inter, state.interStatus) {
                InterstitialAdManager.show(activity, InterAd.IN_APP) { toast(R.string.sample_show_inter) }
            }
            ActionCard(R.string.sample_show_inter_native_full, state.nativeFullStatus) {
                InterstitialAdManager.showWithNativeFull(activity, InterAd.IN_APP, NativeAd.FULL_ALL) {}
            }
            ActionCard(R.string.sample_show_reward, state.rewardStatus) {
                var earned = false
                RewardAdManager.show(activity, RewardAd.IN_APP, object : RewardShowCallback {
                    override fun onRewardEarned(amount: Int, type: String) {
                        earned = true
                        toast(R.string.sample_reward_earned, amount, type)
                    }

                    override fun onNext() {
                        if (!earned) toast(R.string.sample_reward_skipped)
                    }

                    override fun onSkipped(reason: SkipReason) = Unit
                })
            }
            ActionCard(R.string.sample_open_detail, state.interStatus) {
                InterstitialAdManager.show(activity, InterAd.IN_APP) { navController.navigate(AppScreen.DetailScreen.buildRoute(title = "Detail from Home")) }
            }

            SectionTitle(R.string.sample_section_flow)
            ActionCard(R.string.sample_open_paywall) {
                navController.navigate(Screen.PaywallScreen.buildRoute(source = PaywallSource.HOME))
            }
            ActionCard(R.string.sample_change_language) {
                navController.navigate(Screen.LanguageScreen.buildRoute())
            }
            ActionCard(R.string.sample_uninstall_flow) {
                navController.navigate(Screen.UninstallConfirmScreen.buildRoute())
            }
            ActionCard(R.string.sample_privacy_options) {
                activity?.let { act ->
                    val consent = ConsentManager(act)
                    if (consent.isPrivacyOptionsRequired()) consent.showPrivacyOptionsForm() else toast(R.string.sample_no)
                }
            }
            ActionCard(R.string.sample_restart_flow) {
                (activity as? MonetFlowActivity)?.restartFromSplash()
            }

            InfoRow(R.string.sample_native_status, state.nativeStatus)
            nativeHelper?.let { NativeAdHelperView(it) }
            InfoRow(R.string.sample_banner_status, state.bannerStatus)
        }

        BannerBottomBar(showBanner = !state.isPremium)
    }

    if (state.isAutoStartVisible) {
        AutoStartDialog(
            onAllow = { viewModel.onIntent(HomeIntent.AllowAutoStart) },
            onLater = { viewModel.onIntent(HomeIntent.LaterAutoStart) }
        )
    }
}

@Composable
private fun SectionTitle(@StringRes title: Int) {
    Text(
        text = stringResource(title),
        style = MaterialTheme.typography.labelLarge.copy(color = AppTheme.colors.textSecondary, fontWeight = FontWeight.SemiBold),
        modifier = Modifier.padding(top = 8.dp)
    )
}

@Composable
private fun InfoRow(@StringRes label: Int, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(label), color = AppTheme.colors.textSecondary, modifier = Modifier.weight(1f))
        Text(value, color = AppTheme.colors.textPrimary, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ActionCard(@StringRes label: Int, status: String? = null, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppTheme.colors.surfaceVariant, CARD_SHAPE)
            .safeClick(shape = CARD_SHAPE) { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Text(
            text = stringResource(label),
            style = MaterialTheme.typography.bodyLarge.copy(color = AppTheme.colors.textPrimary, fontWeight = FontWeight.Medium)
        )
        if (status != null) {
            Text(
                text = status,
                style = MaterialTheme.typography.bodySmall.copy(color = if (status == "ON") STATUS_ON else STATUS_OFF)
            )
        }
    }
}

