package com.libads.monet.app.ads

import com.libads.monet.app.BuildConfig
import com.libads.monet.app.R
import com.libads.monet.app.common.config.FacebookInitializer
import com.libads.monet.app.presentation.a_config.route.AppRoutes
import com.libads.monet.flow.billing.PlanPeriod
import com.libads.monet.flow.config.FirebaseRemoteConfigSource
import com.libads.monet.flow.config.FlowShortcut
import com.libads.monet.flow.config.MonetFlowConfig
import com.libads.monet.flow.config.PaywallConfig
import com.libads.monet.flow.config.UninstallConfig
import com.libads.monet.flow.config.UninstallReason
import com.libads.monet.flow.language.FlowLanguages
import com.libads.monet.flow.nav.Screen
import com.libads.monet.kit.config.MonetAdsConfig
import com.libads.monetbuild.config.AdjustConfig
import com.libads.monetbuild.config.AppsflyerConfig

object AppMonetConfig {

    fun ads(): MonetAdsConfig = MonetAdsConfig(
        isDebug = BuildConfig.build_debug,
        units = AppAdUnits.registry(),
        resumeUnitKey = AppAdUnits.AOA_INAPP,
        remoteConfigKey = MonetAdsConfig.DEFAULT_REMOTE_CONFIG_KEY,
        testDeviceIds = BuildConfig.TEST_DEVICE_IDS.split(",").map { it.trim() }.filter { it.isNotEmpty() },
        disableResumeAdActivities = emptyList(),
        adjust = AdjustConfig(
            enableAdjust = BuildConfig.ADJUST_TOKEN.isNotBlank(),
            adjustToken = BuildConfig.ADJUST_TOKEN,
        ),
        appsflyer = AppsflyerConfig(
            enableAppsflyer = BuildConfig.APPSFLYER_DEV_KEY.isNotBlank(),
            appsflyerToken = BuildConfig.APPSFLYER_DEV_KEY,
        ),
        enableFacebook = FacebookInitializer.isInitialized,
        initSdkBeforeConsent = false,
        forceLightAdActivityBars = false,
    )

    fun flow(): MonetFlowConfig = MonetFlowConfig(
        ads = AppFlowAds.CONFIG,
        languages = FlowLanguages.DEFAULT,
        introPageCount = 4,
        paywall = PaywallConfig(
            productIds = mapOf(
                PlanPeriod.WEEKLY to "weekly_premium_4.99",
                PlanPeriod.MONTHLY to "monthly_premium_9.99",
                PlanPeriod.YEARLY to "yearly_premium_49.99",
            ),
            defaultPeriod = PlanPeriod.YEARLY,
            closeDelaySeconds = 3L,
        ),
        uninstall = UninstallConfig(
            enabled = true,
            reasons = listOf(
                UninstallReason("JARGON", R.string.uninstall_reason_jargon),
                UninstallReason("INACCURATE", R.string.uninstall_reason_inaccurate),
                UninstallReason.PAYWALL,
                UninstallReason("COMPLEX_UI", R.string.uninstall_reason_complex_ui),
                UninstallReason.NOTIFICATION,
                UninstallReason.CRASH,
                UninstallReason.STORAGE,
                UninstallReason.OTHER,
            ),
            otherMaxLength = 300,
            extraShortcuts = listOf(
                FlowShortcut(AppRoutes.SHORTCUT_TAROT, R.string.sample_shortcut_tarot, R.drawable.ic_shortcut_tarot),
            ),
        ),
        homeRoute = Screen.HomeScreen.route,
        welcomeNextDelayMs = 1_500L,
        remoteConfigSource = FirebaseRemoteConfigSource(
            minimumFetchIntervalSeconds = BuildConfig.Minimum_Fetch,
            defaultsRes = R.xml.remote_config_defaults,
            fetchTimeoutSeconds = 10L,
            forceUpdateKey = "force_update",
        ),
        showNoInternetDialog = true,
        restartOnReconnect = true,
        enableAdsDebugScreen = BuildConfig.DEBUG,
    )
}
