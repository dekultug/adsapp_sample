package com.libads.monet.app.common.config

import android.app.Application
import android.util.Log
import com.facebook.FacebookSdk
import com.facebook.appevents.AppEventsLogger
import com.libads.monet.app.R

object FacebookInitializer {
    private const val TAG = "FacebookInitializer"

    val isInitialized: Boolean get() = FacebookSdk.isInitialized()

    fun init(app: Application) {
        if (isInitialized) return
        val appId = AppConfigHelper.facebookId.ifBlank { app.getString(R.string.facebook_app_id) }.trim()
        val clientToken = AppConfigHelper.facebookClientToken.ifBlank { app.getString(R.string.facebook_client_token) }.trim()
        if (appId.isEmpty() || clientToken.isEmpty()) {
            Log.d(TAG, "skip: thiếu facebookId hoặc facebookClientToken")
            return
        }
        runCatching {
            FacebookSdk.setApplicationId(appId)
            FacebookSdk.setClientToken(clientToken)
            FacebookSdk.sdkInitialize(app)
            AppEventsLogger.activateApp(app)
        }.onFailure { Log.e(TAG, "init failed", it) }
    }
}
