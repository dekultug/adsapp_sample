package com.libads.monet.app.presentation.language

import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.libads.monet.flow.common.extension.compose.scrollToItemIfHidden
import com.libads.monet.app.presentation.language.component.LanguageContent
import com.libads.monet.flow.language.LanguageActions
import com.libads.monet.flow.language.LanguageStep
import com.libads.monet.flow.language.LanguageUiState

@Composable
fun LanguageScreen(state: LanguageUiState, actions: LanguageActions) {
    val listState = rememberLazyListState()
    val target = state.languages.indexOf(state.selected ?: state.recommended)

    LaunchedEffect(state.step) {
        if (state.step != LanguageStep.PREPARING) {
            listState.scrollToItemIfHidden(target, animate = state.step == LanguageStep.CONFIRM && state.isFirstFlow)
        }
    }

    LanguageContent(
        step = state.step,
        languages = state.languages,
        recommended = state.recommended,
        selected = state.selected,
        listState = listState,
        isFromSplash = state.isFirstFlow,
        prepareDurationMs = state.prepareDurationMs.toInt(),
        loadingDurationMs = state.loadingDurationMs.toInt(),
        onPrepareFinished = actions.prepareFinished,
        onLoadingFinished = actions.loadingFinished,
        onSelect = actions.select,
        onConfirm = actions.confirm,
        onBack = actions.back,
        nativeAd = state.nativeAd,
    )
}
