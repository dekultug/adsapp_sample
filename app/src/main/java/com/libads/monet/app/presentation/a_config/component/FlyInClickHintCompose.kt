package com.libads.monet.app.presentation.a_config.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.libads.monet.app.R

private val HINT_SIZE = 60.dp
private const val HINT_FLY_MS = 800

@Composable
fun FlyInClickHint(
    modifier: Modifier = Modifier,
    startX: Dp = (-160).dp,
    startY: Dp = 240.dp
) {
    val flight = remember { Animatable(0f) }
    val arrived by remember { derivedStateOf { flight.value >= 1f } }

    LaunchedEffect(Unit) {
        flight.animateTo(1f, tween(durationMillis = HINT_FLY_MS, easing = FastOutSlowInEasing))
    }

    PlayAnimationCompose(
        modifier = modifier
            .requiredSize(HINT_SIZE)
            .graphicsLayer {
                val remaining = 1f - flight.value
                translationX = startX.toPx() * remaining
                translationY = startY.toPx() * remaining
                alpha = flight.value
            },
        file = R.raw.click,
        isPlaying = arrived
    )
}
