package com.libads.monet.app.common.config

import com.libads.monet.flow.core.MonetFlow

object AppConfigHelper {
    val isDefaultDarkTheme: Boolean get() = MonetFlow.remoteConfig.getBoolean("isDefaultDarkTheme", false)

    val facebookId: String get() = MonetFlow.remoteConfig.getString("facebookId")

    val facebookClientToken: String get() = MonetFlow.remoteConfig.getString("facebookClientToken")
}
