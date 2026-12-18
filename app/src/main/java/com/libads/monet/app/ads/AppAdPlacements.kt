package com.libads.monet.app.ads

import com.libads.monet.flow.config.FlowAds

import com.libads.monet.app.R
import com.libads.monet.kit.placement.BannerPlacement
import com.libads.monet.kit.placement.InterPlacement
import com.libads.monet.kit.placement.NativePlacement
import com.libads.monet.kit.placement.OpenPlacement
import com.libads.monet.kit.placement.RewardPlacement

// Tên placement giữ đúng chuỗi cũ (native_language_1, inter_in_app…) để số liệu GA4 không đứt mạch
object InterAd {
    val SPLASH = InterPlacement("splash", AppAdUnits.INTER_SPLASH)
    val IN_APP = InterPlacement("in_app", AppAdUnits.INTER_INAPP)
}

object OpenAd {
    val SPLASH = OpenPlacement("splash", AppAdUnits.AOA_SPLASH)
}

object BannerAd {
    val IN_APP = BannerPlacement("in_app", AppAdUnits.BANNER_INAPP)
}

object RewardAd {
    val IN_APP = RewardPlacement("in_app", AppAdUnits.REWARD_INAPP)
}

object NativeAd {
    val SPLASH = NativePlacement("splash", AppAdUnits.NATIVE_SPLASH, R.layout.layout_native_splash, R.layout.shimmer_native_inapp)
    val FULL_SPLASH = NativePlacement("full_splash", AppAdUnits.NATIVE_FULL_SPLASH, R.layout.layout_native_full_splash, R.layout.shimmer_native_full)
    val LANGUAGE_1 = NativePlacement("language_1", AppAdUnits.NATIVE_LANGUAGE_1, R.layout.layout_native_language_1, R.layout.shimmer_native_language)
    val LANGUAGE_2 = NativePlacement("language_2", AppAdUnits.NATIVE_LANGUAGE_2, R.layout.layout_native_language_2, R.layout.shimmer_native_language)
    val LANGUAGE_3 = NativePlacement("language_3", AppAdUnits.NATIVE_LANGUAGE_3, R.layout.layout_native_language_3, R.layout.shimmer_native_language)
    val LANGUAGE_4 = NativePlacement("language_4", AppAdUnits.NATIVE_LANGUAGE_4, R.layout.layout_native_language_4, R.layout.shimmer_native_language)
    val INTRO_1 = NativePlacement("intro_1", AppAdUnits.NATIVE_ONBOARD_1, R.layout.layout_native_intro_1, R.layout.shimmer_native_inapp)
    val INTRO_2 = NativePlacement("intro_2", AppAdUnits.NATIVE_ONBOARD_2, R.layout.layout_native_intro_2, R.layout.shimmer_native_inapp)
    val INTRO_3 = NativePlacement("intro_3", AppAdUnits.NATIVE_ONBOARD_3, R.layout.layout_native_intro_3, R.layout.shimmer_native_inapp)
    val INTRO_4 = NativePlacement("intro_4", AppAdUnits.NATIVE_ONBOARD_4, R.layout.layout_native_intro_4, R.layout.shimmer_native_inapp)
    val INTRO_FULL_1 = NativePlacement("intro_full_1", AppAdUnits.NATIVE_FULL_ONBOARD_1, R.layout.layout_native_full_intro1, R.layout.shimmer_native_full)
    val INTRO_FULL_2 = NativePlacement("intro_full_2", AppAdUnits.NATIVE_FULL_ONBOARD_2, R.layout.layout_native_full_intro2, R.layout.shimmer_native_full)
    val INTRO_FULL_3 = NativePlacement("intro_full_3", AppAdUnits.NATIVE_FULL_ONBOARD_3, R.layout.layout_native_full_intro3, R.layout.shimmer_native_full)
    val INTRO_FULL_4 = NativePlacement("intro_full_4", AppAdUnits.NATIVE_FULL_ONBOARD_4, R.layout.layout_native_full_intro4, R.layout.shimmer_native_full)
    val INAPP = NativePlacement("inapp", AppAdUnits.NATIVE_INAPP, R.layout.layout_native_inapp, R.layout.shimmer_native_inapp)
    val FULL_ALL = NativePlacement("full_all", AppAdUnits.NATIVE_FULL_ALL, R.layout.layout_native_full_all, R.layout.shimmer_native_full)
}

object AppFlowAds {
    val CONFIG = FlowAds(
        interSplash = InterAd.SPLASH,
        openSplash = OpenAd.SPLASH,
        nativeSplash = NativeAd.SPLASH,
        nativeFullSplash = NativeAd.FULL_SPLASH,
        nativeLanguage = listOf(NativeAd.LANGUAGE_1, NativeAd.LANGUAGE_2, NativeAd.LANGUAGE_3, NativeAd.LANGUAGE_4),
        nativeIntro = listOf(NativeAd.INTRO_1, NativeAd.INTRO_2, NativeAd.INTRO_3, NativeAd.INTRO_4),
        nativeIntroFull = listOf(NativeAd.INTRO_FULL_1, NativeAd.INTRO_FULL_2, NativeAd.INTRO_FULL_3, NativeAd.INTRO_FULL_4),
        interInApp = InterAd.IN_APP,
        nativeFullAll = NativeAd.FULL_ALL,
        nativeInApp = NativeAd.INAPP,
    )
}
