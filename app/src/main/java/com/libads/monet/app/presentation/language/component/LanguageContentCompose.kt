package com.libads.monet.app.presentation.language.component

import androidx.compose.foundation.background
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.libads.monet.flow.common.extension.compose.ScaffoldApp
import com.libads.monet.app.presentation.language.model.getResDescription
import com.libads.monet.flow.language.FlowLanguage
import com.libads.monet.flow.language.FlowLanguages
import com.libads.monet.flow.language.LanguageStep as LANGUAGE_STEP

private val PROGRESS_SLOT_HEIGHT = 4.dp

@Preview(showBackground = true)
@Composable
fun LanguageContent(
    step: LANGUAGE_STEP = LANGUAGE_STEP.CONFIRM,
    languages: List<FlowLanguage> = FlowLanguages.DEFAULT,
    recommended: FlowLanguage = FlowLanguages.EN,
    selected: FlowLanguage? = null,
    listState: LazyListState = rememberLazyListState(),
    isFromSplash: Boolean = true,
    prepareDurationMs: Int = 0,
    loadingDurationMs: Int = 0,
    onPrepareFinished: () -> Unit = {},
    onLoadingFinished: () -> Unit = {},
    onSelect: (FlowLanguage) -> Unit = {},
    onConfirm: () -> Unit = {},
    onBack: () -> Unit = {},

    nativeAd: @Composable (() -> Unit)? = null,
) {
    ScaffoldApp(
        modifier = Modifier.fillMaxSize(),
        containerColor = AppTheme.colors.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppTheme.colors.background)
                .padding(paddingValues)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(PROGRESS_SLOT_HEIGHT)
            ) {
                if (step == LANGUAGE_STEP.PREPARING) {
                    LanguagePrepareProgress(
                        durationMs = prepareDurationMs,
                        onFinished = onPrepareFinished
                    )
                }
            }

            LanguageTopBar(
                modifier = Modifier.zIndex(1f),
                showBack = !isFromSplash,
                descriptionRes = step.getResDescription(isFromSplash),
                onBack = onBack
            ) {
                LanguageDoneAction(
                    step = step,
                    enabled = selected != null,
                    showHint = isFromSplash && step == LANGUAGE_STEP.CONFIRM,
                    loadingDurationMs = loadingDurationMs,
                    onLoadingFinished = onLoadingFinished,
                    onClick = onConfirm
                )
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(languages, key = { it.code }) { language ->
                    LanguageItemCompose(
                        language = language,
                        isSelected = selected == language,
                        isRecommended = recommended == language,
                        enabled = step != LANGUAGE_STEP.PREPARING,
                        showClickHint = step == LANGUAGE_STEP.PICK && recommended == language,
                        onClick = { onSelect(language) }
                    )
                }
            }

            Spacer(modifier = Modifier.size(4.dp))

            nativeAd?.invoke()
        }
    }
}
