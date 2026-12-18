package com.libads.monet.app.presentation.intro

import androidx.compose.runtime.Composable
import com.libads.monet.app.presentation.intro.component.FieldIntroFullScreenItem
import com.libads.monet.app.presentation.intro.component.IntroPage
import com.libads.monet.app.presentation.intro.model.INTRO_TYPE
import com.libads.monet.flow.intro.FullAdSlot
import com.libads.monet.flow.intro.IntroActions
import com.libads.monet.flow.intro.IntroPageUiState

@Composable
fun IntroPageScreen(state: IntroPageUiState, actions: IntroActions) {
    IntroPage(
        type = INTRO_TYPE.entries[state.index.coerceIn(0, INTRO_TYPE.entries.lastIndex)],
        pageCount = state.totalPositions,
        pageIndex = state.position,
        isHasDotNext = state.hasDotNext,
        onNext = actions.next,
        nativeAd = state.nativeAd,
    )
}

@Composable
fun IntroFullAdScreen(slot: FullAdSlot, next: () -> Unit) {
    FieldIntroFullScreenItem(slot = slot, onNextAction = next)
}
