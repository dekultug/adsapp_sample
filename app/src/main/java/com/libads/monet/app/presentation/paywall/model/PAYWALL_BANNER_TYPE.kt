package com.libads.monet.app.presentation.paywall.model

import androidx.annotation.DrawableRes
import com.libads.monet.app.R

enum class PAYWALL_BANNER_TYPE { HOROSCOPE, PALM, TAROT, LOVE, DESTINY }

@DrawableRes
fun PAYWALL_BANNER_TYPE.getResImage(): Int = when (this) {
    PAYWALL_BANNER_TYPE.HOROSCOPE -> R.drawable.bg_intro_paywall_1
    PAYWALL_BANNER_TYPE.PALM -> R.drawable.bg_intro_paywall_2
    PAYWALL_BANNER_TYPE.TAROT -> R.drawable.bg_paywall_3
    PAYWALL_BANNER_TYPE.LOVE -> R.drawable.bg_paywall_4
    PAYWALL_BANNER_TYPE.DESTINY -> R.drawable.bg_paywall_5
}
