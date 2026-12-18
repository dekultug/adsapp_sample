package com.libads.monet.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.libads.monet.flow.common.autostart.BackgroundReliabilityHelper
import com.libads.monet.app.presentation.home.model.HomeEffect
import com.libads.monet.app.presentation.home.model.HomeIntent
import com.libads.monet.app.presentation.home.model.HomeState
import com.libads.monet.flow.core.MonetFlow
import com.libads.monet.flow.uninstall.PendingShortcut
import com.libads.monet.kit.MonetAds
import com.libads.monet.app.ads.BannerAd
import com.libads.monet.app.ads.InterAd
import com.libads.monet.app.ads.NativeAd
import com.libads.monet.app.ads.RewardAd
import com.libads.monet.kit.placement.AdPlacement
import com.libads.monet.kit.status.AdsStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {
    private val _state = MutableStateFlow(HomeState(shortcut = PendingShortcut.consume()))
    val state = _state.asStateFlow()

    private val _effect = Channel<HomeEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    init {
        refresh()
        showAutoStartIfNeeded()
        viewModelScope.launch {
            MonetFlow.billing.isPremium.collect { refresh() }
        }
    }

    fun onIntent(intent: HomeIntent) {
        when (intent) {
            HomeIntent.AllowAutoStart -> allowAutoStart()
            HomeIntent.LaterAutoStart -> _state.update { it.copy(isAutoStartVisible = false) }
            HomeIntent.Refresh -> refresh()
        }
    }

    private fun refresh() {
        val global = AdsStatus.global()
        _state.update {
            it.copy(
                isPremium = MonetFlow.isPremium,
                adsAllowed = global.adsAllowed,
                licenseText = if (global.licenseValid) "OK" else global.licenseDetail,
                languageCode = MonetFlow.languageCode(),
                blockReasons = global.reasons.joinToString("; ") { r -> r.label },
                interStatus = statusOf(InterAd.IN_APP),
                rewardStatus = statusOf(RewardAd.IN_APP),
                nativeFullStatus = statusOf(NativeAd.FULL_ALL),
                nativeStatus = statusOf(NativeAd.INAPP),
                bannerStatus = statusOf(BannerAd.IN_APP),
            )
        }
        AdsStatus.log()
    }

    private fun statusOf(placement: AdPlacement): String =
        AdsStatus.whyDisabled(placement)?.let { "OFF · $it" } ?: "ON"

    private fun showAutoStartIfNeeded() {
        if (!BackgroundReliabilityHelper.shouldShowAutoStartPrompt()) return
        BackgroundReliabilityHelper.markAutoStartPromptShown()
        _state.update { it.copy(isAutoStartVisible = true) }
    }

    private fun allowAutoStart() {
        _state.update { it.copy(isAutoStartVisible = false) }
        viewModelScope.launch { _effect.send(HomeEffect.OpenAutoStartSettings) }
    }
}
