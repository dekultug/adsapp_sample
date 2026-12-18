package com.libads.monet.app.presentation.welcome.component

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.verticalFadeMask
import com.libads.monet.app.ui.theme.themedRes

private const val BREATHE_SCALE_MIN = 1.02f
private const val BREATHE_SCALE_MAX = 1.06f
private const val BREATHE_DURATION_MS = 2600
private const val FLOAT_OFFSET_DP = 6f
private const val FLOAT_DURATION_MS = 3400
private const val GLOW_SCALE = 1.15f
private const val GLOW_ALPHA = 0.55f
private const val FADE_TOP = 0.2f
private const val FADE_BOTTOM = 0.28f

@Preview(showBackground = true)
@Composable
fun WelcomeHero(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "welcome_hero")
    val scale by transition.animateFloat(
        initialValue = BREATHE_SCALE_MIN,
        targetValue = BREATHE_SCALE_MAX,
        animationSpec = infiniteRepeatable(tween(BREATHE_DURATION_MS, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "welcome_hero_scale"
    )
    val floatY by transition.animateFloat(
        initialValue = -FLOAT_OFFSET_DP,
        targetValue = FLOAT_OFFSET_DP,
        animationSpec = infiniteRepeatable(tween(FLOAT_DURATION_MS, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "welcome_hero_float"
    )

    Box(modifier = modifier.verticalFadeMask(topFraction = FADE_TOP, bottomFraction = FADE_BOTTOM)) {
        ImageResource(
            painter = painterResource(themedRes(R.drawable.bg_welcome, R.drawable.bg_welcome_dark)),
            contentScale = ContentScale.Crop,
            alpha = GLOW_ALPHA,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = GLOW_SCALE * scale
                    scaleY = GLOW_SCALE * scale
                }
                .blur(24.dp)
        )

        ImageResource(
            painter = painterResource(themedRes(R.drawable.bg_welcome, R.drawable.bg_welcome_dark)),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationY = floatY * density
                }
        )
    }
}
