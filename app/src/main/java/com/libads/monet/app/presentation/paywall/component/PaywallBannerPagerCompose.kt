package com.libads.monet.app.presentation.paywall.component

import androidx.compose.animation.core.FastOutSlowInEasing
import com.libads.monet.app.ui.theme.AppTheme
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.app.presentation.a_config.component.PagerDotsIndicator
import com.libads.monet.app.presentation.paywall.model.PAYWALL_BANNER_TYPE
import com.libads.monet.app.presentation.paywall.model.getResImage
import com.libads.monet.app.ui.theme.ColorF2A51A
import kotlinx.coroutines.delay
import kotlin.math.absoluteValue

private const val BANNER_ASPECT_RATIO = 328f / 182f
private const val AUTO_SCROLL_MS = 3_000L
private const val SCROLL_DURATION_MS = 700
private const val LOOP_MULTIPLIER = 1_000
private const val MIN_SCALE = 0.85f
private const val MIN_ALPHA = 0.5f
private val BANNER_SHAPE = RoundedCornerShape(20.dp)

@Preview(showBackground = true)
@Composable
fun PaywallBannerPager(modifier: Modifier = Modifier) {
    val banners = PAYWALL_BANNER_TYPE.entries
    val loopCount = banners.size * LOOP_MULTIPLIER
    val pagerState = rememberPagerState(initialPage = loopCount / 2 - (loopCount / 2) % banners.size) { loopCount }

    LaunchedEffect(pagerState.settledPage) {
        delay(AUTO_SCROLL_MS)
        pagerState.animateScrollToPage(
            page = pagerState.settledPage + 1,
            animationSpec = tween(SCROLL_DURATION_MS, easing = FastOutSlowInEasing)
        )
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(BANNER_ASPECT_RATIO)
        ) { page ->
            val offset = pagerState.offsetOf(page)
            ImageResource(
                painter = painterResource(banners[page % banners.size].getResImage()),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val fraction = 1f - offset.absoluteValue.coerceIn(0f, 1f)
                        val scale = MIN_SCALE + (1f - MIN_SCALE) * fraction
                        scaleX = scale
                        scaleY = scale
                        alpha = MIN_ALPHA + (1f - MIN_ALPHA) * fraction
                    }
                    .clip(BANNER_SHAPE)
            )
        }

        PagerDotsIndicator(
            count = banners.size,
            current = pagerState.currentPage % banners.size,
            selectedColor = ColorF2A51A,
            unselectedColor = AppTheme.colors.outline
        )
    }
}

private fun PagerState.offsetOf(page: Int): Float =
    (currentPage - page) + currentPageOffsetFraction
