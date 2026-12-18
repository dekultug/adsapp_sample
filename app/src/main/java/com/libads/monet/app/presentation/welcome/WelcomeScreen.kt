package com.libads.monet.app.presentation.welcome

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.libads.monet.app.presentation.welcome.component.WelcomeHero
import com.libads.monet.app.presentation.welcome.component.WelcomeIntro
import com.libads.monet.app.presentation.welcome.component.WelcomeTopAction
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.flow.welcome.WelcomeActions
import com.libads.monet.flow.welcome.WelcomeUiState

private const val HERO_ASPECT_RATIO = 360f / 378f
private const val TOP_SPACE_WEIGHT = 1f
private const val BOTTOM_SPACE_WEIGHT = 1.2f

@Composable
fun WelcomeScreen(state: WelcomeUiState, actions: WelcomeActions) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(TOP_SPACE_WEIGHT))
            WelcomeHero(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(HERO_ASPECT_RATIO)
            )
            Spacer(modifier = Modifier.height(48.dp))
            WelcomeIntro()
            Spacer(modifier = Modifier.weight(BOTTOM_SPACE_WEIGHT))
            state.nativeAd?.invoke()
        }
        WelcomeTopAction(
            showNext = state.showNext,
            onNext = actions.next,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(top = 8.dp, end = 8.dp)
        )
    }
}
