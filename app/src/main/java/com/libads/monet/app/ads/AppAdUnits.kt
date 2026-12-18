package com.libads.monet.app.ads

import com.libads.monet.app.BuildConfig
import com.libads.monet.kit.config.AdFormat
import com.libads.monet.kit.config.AdUnit
import com.libads.monet.kit.config.AdUnitRegistry

/** Key trùng tên field trong `units` của JSON `ads_config`; id mặc định lấy theo flavor từ adsconfig.properties. */
object AppAdUnits {
    const val AOA_SPLASH = "aoa_splash"
    const val INTER_SPLASH = "int_splash"
    const val NATIVE_SPLASH = "nt_splash"
    const val NATIVE_FULL_SPLASH = "nt_full_splash"
    const val NATIVE_LANGUAGE_1 = "nt_lang1"
    const val NATIVE_LANGUAGE_2 = "nt_lang2"
    const val NATIVE_LANGUAGE_3 = "nt_lang3"
    const val NATIVE_LANGUAGE_4 = "nt_lang4"
    const val NATIVE_ONBOARD_1 = "nt_onb1"
    const val NATIVE_ONBOARD_2 = "nt_onb2"
    const val NATIVE_ONBOARD_3 = "nt_onb3"
    const val NATIVE_ONBOARD_4 = "nt_onb4"
    const val NATIVE_FULL_ONBOARD_1 = "nt_full_onb1"
    const val NATIVE_FULL_ONBOARD_2 = "nt_full_onb2"
    const val NATIVE_FULL_ONBOARD_3 = "nt_full_onb3"
    const val NATIVE_FULL_ONBOARD_4 = "nt_full_onb4"
    const val AOA_INAPP = "aoa"
    const val INTER_INAPP = "int_inapp"
    const val NATIVE_INAPP = "nt_inapp"
    const val NATIVE_FULL_ALL = "nt_full_all"
    const val BANNER_INAPP = "bn_inapp"
    const val REWARD_INAPP = "rv_inapp"

    fun registry(): AdUnitRegistry = AdUnitRegistry(
        listOf(
            AdUnit(AOA_SPLASH, AdFormat.APP_OPEN, BuildConfig.aoa_splash),
            AdUnit(INTER_SPLASH, AdFormat.INTERSTITIAL, BuildConfig.int_splash),
            AdUnit(NATIVE_SPLASH, AdFormat.NATIVE, BuildConfig.nt_splash),
            AdUnit(NATIVE_FULL_SPLASH, AdFormat.NATIVE, BuildConfig.nt_full_splash),
            AdUnit(NATIVE_LANGUAGE_1, AdFormat.NATIVE, BuildConfig.nt_lang1),
            AdUnit(NATIVE_LANGUAGE_2, AdFormat.NATIVE, BuildConfig.nt_lang2),
            AdUnit(NATIVE_LANGUAGE_3, AdFormat.NATIVE, BuildConfig.nt_lang3),
            AdUnit(NATIVE_LANGUAGE_4, AdFormat.NATIVE, BuildConfig.nt_lang4),
            AdUnit(NATIVE_ONBOARD_1, AdFormat.NATIVE, BuildConfig.nt_onb1),
            AdUnit(NATIVE_ONBOARD_2, AdFormat.NATIVE, BuildConfig.nt_onb2),
            AdUnit(NATIVE_ONBOARD_3, AdFormat.NATIVE, BuildConfig.nt_onb3),
            AdUnit(NATIVE_ONBOARD_4, AdFormat.NATIVE, BuildConfig.nt_onb4),
            AdUnit(NATIVE_FULL_ONBOARD_1, AdFormat.NATIVE, BuildConfig.nt_full_onb1),
            AdUnit(NATIVE_FULL_ONBOARD_2, AdFormat.NATIVE, BuildConfig.nt_full_onb2),
            AdUnit(NATIVE_FULL_ONBOARD_3, AdFormat.NATIVE, BuildConfig.nt_full_onb3),
            AdUnit(NATIVE_FULL_ONBOARD_4, AdFormat.NATIVE, BuildConfig.nt_full_onb4),
            AdUnit(AOA_INAPP, AdFormat.APP_OPEN, BuildConfig.aoa),
            AdUnit(INTER_INAPP, AdFormat.INTERSTITIAL, BuildConfig.int_inapp),
            AdUnit(NATIVE_INAPP, AdFormat.NATIVE, BuildConfig.nt_inapp),
            AdUnit(NATIVE_FULL_ALL, AdFormat.NATIVE, BuildConfig.nt_full_all),
            AdUnit(BANNER_INAPP, AdFormat.BANNER, BuildConfig.bn_inapp),
            AdUnit(REWARD_INAPP, AdFormat.REWARD, BuildConfig.rv_inapp),
        )
    )
}
