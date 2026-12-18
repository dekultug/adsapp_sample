package com.libads.monet.app.presentation.home.model

import androidx.annotation.StringRes

data class HomeState(
    val isAutoStartVisible: Boolean = false,
    val isPremium: Boolean = false,
    val adsAllowed: Boolean = false,
    val licenseText: String = "",
    val languageCode: String = "",
    val shortcut: String? = null,
    val blockReasons: String = "",
    val interStatus: String = "",
    val rewardStatus: String = "",
    val nativeFullStatus: String = "",
    val nativeStatus: String = "",
    val bannerStatus: String = "",
)

sealed interface HomeIntent {
    data object AllowAutoStart : HomeIntent
    data object LaterAutoStart : HomeIntent
    data object Refresh : HomeIntent
}

sealed interface HomeEffect {
    data object OpenAutoStartSettings : HomeEffect
    data class Toast(@StringRes val message: Int, val args: List<Any> = emptyList()) : HomeEffect
}
