package com.libads.monet.app.presentation.a_config.route

import com.libads.monet.flow.nav.Screen
import com.libads.monet.flow.nav.buildRoute

sealed class AppScreen(
    route: String,
    queryParams: List<String> = emptyList(),
) : Screen(route, queryParams) {

    data object DetailScreen : AppScreen(
        route = "DetailScreen",
        queryParams = listOf(DETAIL_TITLE_KEY),
    ) {
        fun buildRoute(title: String? = null): String = buildRoute(DETAIL_TITLE_KEY to title)
    }

    companion object {
        const val DETAIL_TITLE_KEY = "DETAIL_TITLE_KEY"
    }
}

object AppRoutes {
    const val SHORTCUT_TAROT = "tarot"
}
