package com.libads.monet.app.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.libads.monet.app.presentation.a_config.preference.AppPreference

object AppThemeState {
    var isDark by mutableStateOf(AppPreference.isDarkTheme)
        private set

    fun update(isDark: Boolean) {
        AppPreference.isDarkTheme = isDark
        this.isDark = isDark
    }

    fun applyRemoteDefault() {
        AppPreference.lockDefaultTheme()
        isDark = AppPreference.isDarkTheme
    }
}
