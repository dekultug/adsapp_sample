package com.libads.monet.app.presentation.paywall.model

import androidx.annotation.StringRes
import com.libads.monet.app.R

enum class PAYWALL_FEATURE_TYPE { NATAL_CHART, COMPATIBILITY, TAROT_PALM, ROADMAP, POTENTIAL, AD_FREE }

@StringRes
fun PAYWALL_FEATURE_TYPE.getResLabel(): Int = when (this) {
    PAYWALL_FEATURE_TYPE.NATAL_CHART -> R.string.paywall_feature_natal_chart
    PAYWALL_FEATURE_TYPE.COMPATIBILITY -> R.string.paywall_feature_compatibility
    PAYWALL_FEATURE_TYPE.TAROT_PALM -> R.string.paywall_feature_tarot_palm
    PAYWALL_FEATURE_TYPE.ROADMAP -> R.string.paywall_feature_roadmap
    PAYWALL_FEATURE_TYPE.POTENTIAL -> R.string.paywall_feature_potential
    PAYWALL_FEATURE_TYPE.AD_FREE -> R.string.paywall_feature_ad_free
}
