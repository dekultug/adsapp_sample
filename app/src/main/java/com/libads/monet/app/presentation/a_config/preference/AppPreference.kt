package com.libads.monet.app.presentation.a_config.preference

import com.libads.monet.app.common.config.AppConfigHelper
import com.libads.monet.flow.core.MonetFlow
import com.libads.monet.flow.language.FlowLanguages
import android.content.Context
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

object AppPreference {
    private lateinit var preferenceConfig: PreferenceConfig

    private fun <T> lazyPref(provider: () -> ReadWriteProperty<Any?, T>): ReadWriteProperty<Any?, T> =
        object : ReadWriteProperty<Any?, T> {
            private val real by lazy(provider)
            override fun getValue(thisRef: Any?, property: KProperty<*>): T =
                real.getValue(thisRef, property)

            override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) =
                real.setValue(thisRef, property, value)
        }

    fun init(context: Context) {
        val preferences = context.getSharedPreferences(context.packageName, Context.MODE_PRIVATE)
        preferenceConfig = PreferenceConfig(preferences)
    }



    val valueLanguageSetting: String get() = FlowLanguages.current(MonetFlow.config.languages).code

    val isPremium: Boolean get() = MonetFlow.isPremium




    private var themeMode by lazyPref {
        preferenceConfig.stringPref(THEME_MODE_KEY, "")
    }

    var isDarkTheme: Boolean
        get() = when (themeMode) {
            THEME_MODE_DARK -> true
            THEME_MODE_LIGHT -> false
            else -> AppConfigHelper.isDefaultDarkTheme
        }
        set(value) {
            themeMode = if (value) THEME_MODE_DARK else THEME_MODE_LIGHT
        }

    fun lockDefaultTheme() {
        if (themeMode?.isEmpty() == true) isDarkTheme = AppConfigHelper.isDefaultDarkTheme
    }

    private const val THEME_MODE_DARK = "dark"
    private const val THEME_MODE_LIGHT = "light"
}
