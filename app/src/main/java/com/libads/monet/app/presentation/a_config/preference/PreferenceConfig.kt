package com.libads.monet.app.presentation.a_config.preference

import android.content.SharedPreferences
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class PreferenceConfig(private val preferences: SharedPreferences) {
    private fun <T> pref(
        key: String,
        default: T,
        getter: SharedPreferences.(String, T) -> T,
        setter: SharedPreferences.Editor.(String, T) -> SharedPreferences.Editor
    ): ReadWriteProperty<Any?, T> = object : ReadWriteProperty<Any?, T> {
        override fun getValue(thisRef: Any?, property: KProperty<*>): T = preferences.getter(key, default)

        override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
            preferences.edit().setter(key, value).apply()
        }
    }

    fun booleanPref(key: String, default: Boolean) =
        pref(key, default, SharedPreferences::getBoolean, SharedPreferences.Editor::putBoolean)

    fun intPref(key: String, default: Int) =
        pref(key, default, SharedPreferences::getInt, SharedPreferences.Editor::putInt)

    fun longPref(key: String, default: Long) =
        pref(key, default, SharedPreferences::getLong, SharedPreferences.Editor::putLong)

    fun floatPref(key: String, default: Float) =
        pref(key, default, SharedPreferences::getFloat, SharedPreferences.Editor::putFloat)

    fun stringPref(key: String, default: String = "") =
        pref(key, default, SharedPreferences::getString, SharedPreferences.Editor::putString)

    fun stringSetPref(key: String, default: Set<String> = emptySet()): ReadWriteProperty<Any?, Set<String>> =
        object : ReadWriteProperty<Any?, Set<String>> {
            override fun getValue(thisRef: Any?, property: KProperty<*>): Set<String> =
                preferences.getStringSet(key, default) ?: default

            override fun setValue(thisRef: Any?, property: KProperty<*>, value: Set<String>) {
                preferences.edit().putStringSet(key, value).apply()
            }
        }
}
