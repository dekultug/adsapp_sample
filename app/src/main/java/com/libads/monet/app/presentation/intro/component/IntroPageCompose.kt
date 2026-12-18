package com.libads.monet.app.presentation.intro.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.extension.compose.verticalFadeMask
import com.libads.monet.app.presentation.a_config.component.PlayAnimationCompose
import com.libads.monet.app.presentation.intro.model.INTRO_TYPE
import com.libads.monet.app.ui.theme.AppTheme

private const val IMAGE_ASPECT = 360f / 395f
private const val IMAGE_FADE_TOP = 0.12f
private const val IMAGE_FADE_BOTTOM = 0.22f

@Preview(showBackground = true)
@Composable
fun IntroPage(
    modifier: Modifier = Modifier,
    type: INTRO_TYPE = INTRO_TYPE.INTRO_1,
    pageCount: Int = 7,
    pageIndex: Int = 0,
    isHasDotNext: Boolean = true,
    onNext: () -> Unit = {},

    nativeAd: (@Composable () -> Unit)? = null,
) {
    val colors = AppTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            ImageResource(
                painter = painterResource(type.bgRes),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(IMAGE_ASPECT)
                    .verticalFadeMask(topFraction = IMAGE_FADE_TOP, bottomFraction = IMAGE_FADE_BOTTOM)
            )
            Text(
                text = stringResource(type.titleRes),
                style = MaterialTheme.typography.titleMedium.copy(
                    color = colors.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                ),
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)
            )
            Text(
                text = stringResource(type.contentRes),
                style = MaterialTheme.typography.bodySmall.copy(
                    color = colors.textSecondary,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                ),
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 4.dp)
            )
            if (isHasDotNext) {
                IntroDotNextRow(pageCount = pageCount, pageIndex = pageIndex, onNext = onNext)
            }
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            if (nativeAd != null) {
                nativeAd()
            } else {
                PlayAnimationCompose(
                    file = R.raw.swipe_left,
                    tint = colors.textSecondary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(2f)
                )
            }
            if (!isHasDotNext) {
                IntroDotNextRow(pageCount = pageCount, pageIndex = pageIndex, onNext = onNext)
            }
        }
    }
}
