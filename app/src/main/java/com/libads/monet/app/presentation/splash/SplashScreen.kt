package com.libads.monet.app.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.libads.monet.app.R
import com.libads.monet.flow.common.extension.compose.HideSystemBars
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.app.presentation.splash.component.SplashStarfield
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.Color7157D9
import com.libads.monet.app.ui.theme.themedRes
import com.libads.monet.flow.splash.SplashUiState

private const val SPLASH_TITLE_VERTICAL_BIAS = 0.35f

@Composable
fun SplashScreen(state: SplashUiState) {
    val colors = AppTheme.colors
    HideSystemBars()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colors.background)
    ) {
        ImageResource(
            painter = painterResource(themedRes(R.drawable.bg_splash_light, R.drawable.bg_splash_dark)),
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier.fillMaxSize()
        )

        SplashStarfield()

        Text(
            text = stringResource(R.string.splash_title),
            modifier = Modifier
                .align(BiasAlignment(horizontalBias = 0f, verticalBias = SPLASH_TITLE_VERTICAL_BIAS))
                .padding(horizontal = 24.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium.copy(
                color = colors.textPrimary,
                fontSize = 22.sp,
                lineHeight = 30.sp,
                fontFamily = FontFamily(Font(R.font.playfairdisplay_extrabold, weight = FontWeight.Bold))
            )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (state.showLoading) {
                Column(
                    modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .clip(RoundedCornerShape(50)),
                        color = Color7157D9,
                        trackColor = colors.progressTrack,
                        gapSize = 0.dp
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    Text(
                        text = "(${stringResource(R.string.warning_ads)})",
                        style = MaterialTheme.typography.bodySmall.copy(color = colors.textPrimary, fontSize = 14.sp)
                    )
                }
            }
            state.nativeAd?.invoke()
        }
    }
}
