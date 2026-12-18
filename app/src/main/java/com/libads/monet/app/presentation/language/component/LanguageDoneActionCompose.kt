package com.libads.monet.app.presentation.language.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.app.presentation.a_config.component.FlyInClickHint
import com.libads.monet.flow.language.LanguageStep as LANGUAGE_STEP
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.runTimedProgress
import com.libads.monet.flow.common.extension.compose.safeClick
import com.libads.monet.app.ui.theme.Color2C57C6
import com.libads.monet.app.ui.theme.Color7157D9

private val ACTION_SIZE = 52.dp
private val ICON_PADDING = 12.dp
private const val DISABLED_ALPHA = 0.5f

@Preview(showBackground = true)
@Composable
fun LanguageDoneAction(
    step: LANGUAGE_STEP = LANGUAGE_STEP.CONFIRM,
    enabled: Boolean = true,
    showHint: Boolean = true,
    loadingDurationMs: Int = 2000,
    onLoadingFinished: () -> Unit = {},
    onClick: () -> Unit = {}
) {
    Box(modifier = Modifier.size(ACTION_SIZE), contentAlignment = Alignment.Center) {
        when (step) {
            LANGUAGE_STEP.PREPARING -> DoneIcon(modifier = Modifier.alpha(DISABLED_ALPHA))
            LANGUAGE_STEP.PICK -> Unit
            LANGUAGE_STEP.LOADING -> LoadingCircle(
                durationMs = loadingDurationMs,
                onFinished = onLoadingFinished
            )

            LANGUAGE_STEP.CONFIRM -> {
                DoneIcon(
                    modifier = Modifier
                        .alpha(if (enabled) 1f else DISABLED_ALPHA)
                        .safeClick(shape = CircleShape) { if (enabled) onClick() }
                )
                if (showHint) FlyInClickHint()
            }
        }
    }
}

@Composable
private fun DoneIcon(modifier: Modifier = Modifier) {
    ImageResource(
        imageVector = ImageVector.vectorResource(R.drawable.ic_tick_black),
        colorFilter = ColorFilter.tint(color = Color7157D9),
        modifier = modifier
            .fillMaxSize()
            .padding(ICON_PADDING)
    )
}

@Composable
private fun LoadingCircle(durationMs: Int, onFinished: () -> Unit) {
    var progress by remember { mutableFloatStateOf(0f) }
    val currentOnFinished by rememberUpdatedState(onFinished)

    LaunchedEffect(durationMs) {
        runTimedProgress(durationMs) { progress = it }
        currentOnFinished()
    }

    CircularProgressIndicator(
        progress = { progress },
        modifier = Modifier
            .fillMaxSize()
            .padding(ICON_PADDING),
        color = Color7157D9,
        trackColor = Color7157D9.copy(alpha = 0.2f),
        strokeWidth = 3.dp
    )
}
