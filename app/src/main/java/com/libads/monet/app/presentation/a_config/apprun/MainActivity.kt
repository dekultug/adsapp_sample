package com.libads.monet.app.presentation.a_config.apprun

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Modifier
import com.libads.monet.app.presentation.a_config.component.BannerBottomBar
import com.libads.monet.flow.common.extension.compose.ScaffoldApp
import com.libads.monet.flow.core.MonetFlow
import androidx.compose.ui.graphics.toArgb
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.libads.monet.app.common.config.FacebookInitializer
import com.libads.monet.app.presentation.a_config.component.EnsureStatusBarVisible
import com.libads.monet.app.presentation.a_config.component.NoInternetDialog
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.libads.monet.app.presentation.a_config.route.AppScreen
import com.libads.monet.flow.nav.Screen
import com.libads.monet.app.presentation.detail.DetailScreen
import com.libads.monet.app.presentation.home.HomeScreen
import com.libads.monet.app.presentation.uninstall.UninstallConfirmScreen
import com.libads.monet.app.presentation.uninstall.UninstallReasonScreen
import com.libads.monet.app.presentation.intro.IntroFullAdScreen
import com.libads.monet.app.presentation.intro.IntroPageScreen
import com.libads.monet.app.presentation.language.LanguageScreen
import com.libads.monet.app.presentation.paywall.PaywallScreen
import com.libads.monet.app.presentation.splash.SplashScreen
import com.libads.monet.app.presentation.welcome.WelcomeScreen
import com.libads.monet.app.ui.theme.AppTheme
import com.libads.monet.app.ui.theme.AppThemeState
import com.libads.monet.app.ui.theme.LibsAdsMonetTheme
import com.libads.monet.flow.common.extension.compose.ScaffoldApp
import com.libads.monet.flow.ui.MonetFlowActivity
import com.libads.monet.flow.ui.MonetFlowUi
import com.libads.monet.kit.ui.NativeFullStyle
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : MonetFlowActivity() {

    override val flowUi = MonetFlowUi(
        splash = { SplashScreen(it) },
        welcome = { state, actions -> WelcomeScreen(state, actions) },
        language = { state, actions -> LanguageScreen(state, actions) },
        introPage = { state, actions -> IntroPageScreen(state, actions) },
        introFullAd = { slot, next -> IntroFullAdScreen(slot, next) },
        paywall = { state, actions -> PaywallScreen(state, actions) },
        uninstallConfirm = { state, actions -> UninstallConfirmScreen(state, actions) },
        uninstallReason = { state, actions -> UninstallReasonScreen(state, actions) },
        noInternet = { openWifi -> NoInternetDialog(onOpenWifiSettings = openWifi) },
    )

    override val nativeFullStyle: NativeFullStyle
        get() = NativeFullStyle(background = AppTheme.colors.background)

    @Composable
    override fun FlowTheme(content: @Composable () -> Unit) {
        LibsAdsMonetTheme {
            EnsureStatusBarVisible()
            content()
        }
    }

    @Composable
    override fun AppScaffold(route: String, content: @Composable (PaddingValues) -> Unit) {
        val isFeatureScreen = route.isNotEmpty() && !Screen.isFlowRoute(route)
        ScaffoldApp(
            modifier = Modifier.fillMaxSize(),
            containerColor = AppTheme.colors.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = { if (isFeatureScreen) BannerBottomBar(showBanner = !MonetFlow.isPremium) },
            content = content,
        )
    }

    override fun NavGraphBuilder.appGraph(navController: NavController) {
        composable(Screen.HomeScreen.fullRoute) { HomeScreen(navController) }
        composable(
            route = AppScreen.DetailScreen.fullRoute,
            arguments = listOf(navArgument(AppScreen.DETAIL_TITLE_KEY) { type = NavType.StringType; nullable = true; defaultValue = null }),
        ) { entry -> DetailScreen(navController, title = entry.arguments?.getString(AppScreen.DETAIL_TITLE_KEY)) }
    }

    override fun onRemoteConfigApplied() {
        AppThemeState.applyRemoteDefault()
        FacebookInitializer.init(application)
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(AppTheme.colors.background.toArgb()))
    }
}
