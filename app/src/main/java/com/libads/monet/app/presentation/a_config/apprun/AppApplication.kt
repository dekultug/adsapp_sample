package com.libads.monet.app.presentation.a_config.apprun

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.google.firebase.FirebaseApp
import com.libads.monet.app.BuildConfig
import com.libads.monet.app.ads.AppAdsCallbacks
import com.libads.monet.app.ads.AppMonetConfig
import com.libads.monet.app.common.config.FacebookInitializer
import com.libads.monet.app.presentation.a_config.preference.AppPreference
import com.libads.monet.flow.common.systembar.FullscreenAdActivity
import com.libads.monet.flow.core.FirebaseFlowListener
import com.libads.monet.flow.core.MonetFlow
import com.libads.monet.kit.MonetAds
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

private var app: Application? = null
fun getApplication() = app ?: throw NullPointerException("application mustn't be init")

@HiltAndroidApp
class AppApplication : Application(), Configuration.Provider {
    companion object {
        const val CHANNEL_ID = "CHANNEL_ID"
    }

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override fun onCreate() {
        super.onCreate()
        app = this
        FirebaseApp.initializeApp(this)
        AppPreference.init(this)
        FacebookInitializer.init(this)
        FullscreenAdActivity.register(this)
        MonetFlow.init(
            application = this,
            licenseKey = BuildConfig.MONET_LICENSE_KEY,
            adsConfig = AppMonetConfig.ads(),
            flowConfig = AppMonetConfig.flow(),
            listener = FirebaseFlowListener(this),
            adListener = AppAdsCallbacks,
            loadingUi = null,
        )
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        MonetAds.onTrimMemory(level)
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder().setWorkerFactory(workerFactory).build()
}
