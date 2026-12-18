package com.libads.monet.app.presentation.paywall

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.libads.monet.flow.common.extension.compose.HandleResource
import com.libads.monet.flow.common.extension.compose.ImageResource
import com.libads.monet.flow.common.state.Resource
import com.libads.monet.flow.common.state.UiException
import com.libads.monet.app.presentation.paywall.component.PaywallBannerPager
import com.libads.monet.app.presentation.paywall.component.PaywallCloseButton
import com.libads.monet.app.presentation.paywall.component.PaywallContinueButton
import com.libads.monet.app.presentation.paywall.component.PaywallFeatureList
import com.libads.monet.app.presentation.paywall.component.PaywallFooter
import com.libads.monet.app.presentation.paywall.component.PaywallPlanList
import com.libads.monet.app.presentation.paywall.component.PaywallPremiumNotice
import com.libads.monet.app.presentation.paywall.component.PaywallRestoreButton
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.themedRes
import com.libads.monet.flow.paywall.PaywallActions
import com.libads.monet.flow.paywall.PaywallUiState

@Composable
fun PaywallScreen(state: PaywallUiState, actions: PaywallActions) {
    val resource: Resource<Unit>? = remember(state.isLoading, state.messageId) {
        when {
            state.isLoading -> Resource.Loading()
            state.errorMessage != null -> Resource.Error(UiException(state.errorMessage ?: 0))
            else -> null
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
    ) {
        ImageResource(
            painter = painterResource(themedRes(R.drawable.bg_background_app, R.drawable.bg_background_app_dark)),
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(modifier = Modifier.padding(top = 12.dp)) {
                    PaywallBannerPager(modifier = Modifier.fillMaxWidth())
                    PaywallRestoreButton(
                        onClick = actions.restore,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(10.dp)
                    )
                    PaywallCloseButton(
                        visible = state.canClose,
                        onClick = actions.close,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp)
                    )
                }
                Text(
                    text = stringResource(R.string.paywall_title),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = AppTheme.colors.textPrimary,
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.playfairdisplay_extrabold, weight = FontWeight.Bold))
                    ),
                    modifier = Modifier.padding(top = 16.dp)
                )
                Text(
                    text = stringResource(R.string.paywall_subtitle),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontSize = 14.sp),
                    modifier = Modifier.padding(top = 6.dp)
                )
                PaywallFeatureList(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, top = 14.dp)
                )
                PaywallPlanList(
                    plans = state.plans,
                    selectedPeriod = state.selectedPeriod,
                    onSelect = actions.select,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                )
            }
            PaywallContinueButton(
                loading = state.isLoading,
                onClick = actions.purchase,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Text(
                text = stringResource(R.string.paywall_auto_renew),
                style = MaterialTheme.typography.bodySmall.copy(color = AppTheme.colors.textSecondary, fontSize = 12.sp),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            )
            PaywallFooter(
                onTermsClick = actions.openTerms,
                onPrivacyClick = actions.openPrivacy,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
        }
        HandleResource(
            state = resource,
            hasLoading = false,
            modifier = Modifier.padding(top = 30.dp)
        )
        PaywallPremiumNotice(
            noticeId = state.alreadyPremiumNoticeId,
            modifier = Modifier.padding(top = 30.dp)
        )
    }
}
