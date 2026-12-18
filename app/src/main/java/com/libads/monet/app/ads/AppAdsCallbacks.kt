package com.libads.monet.app.ads

import com.libads.monet.flow.common.tracking.TrackingEvent
import com.libads.monet.flow.common.tracking.TrackingFirebaseExt
import com.libads.monet.flow.common.tracking.TrackingParam
import com.libads.monet.flow.common.tracking.TrackingSession
import com.libads.monet.kit.callback.AdEventListener
import com.libads.monet.kit.callback.AdInfo
import com.libads.monet.kit.callback.SkipReason
import com.libads.monet.kit.config.AdFormat

// ad_impression + doanh thu do GA4 tự thu khi AdMob đã liên kết Firebase → không log tay để tránh đếm trùng
object AppAdsCallbacks : AdEventListener {

    override fun onShown(info: AdInfo) = trackShowAttempt(info, RESULT_SHOWN)

    override fun onShowFailed(info: AdInfo, code: Int, message: String) = trackShowAttempt(info, RESULT_SHOW_FAILED)

    override fun onSkipped(info: AdInfo, reason: SkipReason) = trackShowAttempt(info, reason.trackingName)

    private fun trackShowAttempt(info: AdInfo, result: String) {
        TrackingFirebaseExt.logEvent(TrackingEvent.ADS_SHOW_ATTEMPT) {
            put(TrackingParam.AD_FORMAT, info.format.trackingName)
            put(TrackingParam.AD_UNIT_NAME, info.unitKey)
            put(TrackingParam.AD_PLACEMENT, "${info.format.placementPrefix()}_${info.placement}")
            put(TrackingParam.RESULT, result)
            put(TrackingParam.SCREEN_NAME, TrackingSession.currentScreen)
        }
    }

    // Giữ đúng định dạng placement cũ: inter_in_app, native_language_1, open_splash…
    private fun AdFormat.placementPrefix(): String = when (this) {
        AdFormat.INTERSTITIAL -> "inter"
        AdFormat.APP_OPEN -> "open"
        AdFormat.NATIVE -> "native"
        AdFormat.BANNER -> "banner"
        AdFormat.REWARD -> "reward"
    }

    private const val RESULT_SHOWN = "shown"
    private const val RESULT_SHOW_FAILED = "show_failed"
}
