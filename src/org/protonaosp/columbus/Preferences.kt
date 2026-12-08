/*
 * SPDX-FileCopyrightText: The Proton AOSP Project
 * SPDX-FileCopyrightText: TheParasiteProject
 * SPDX-FileCopyrightText: DerpFest AOSP
 * SPDX-License-Identifier: GPL-3.0
 */

package org.protonaosp.columbus

import android.content.Context
import android.content.SharedPreferences
import android.os.UserHandle
import android.provider.Settings
import lineageos.providers.LineageSettings
import org.lineageos.internal.util.DeviceKeysConstants.Action
import org.lineageos.internal.util.DeviceKeysConstants.QUICK_TAP_DEFAULT_ACTION

const val PREFS_NAME = "columbus_preferences"

/** Written by LineageParts (Settings > System > Buttons), 0 (light tap) .. 10 (heavy tap). */
const val QUICK_TAP_SENSITIVITY_SETTING = "quick_tap_sensitivity"

fun Context.getDePrefs(): SharedPreferences {
    return createDeviceProtectedStorageContext()
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
}

fun SharedPreferences.getAllowScreenOff(context: Context): Boolean {
    return getBoolean(
        context.getString(R.string.pref_key_allow_screen_off),
        context.resources.getBoolean(R.bool.default_allow_screen_off),
    )
}

fun Context.getSensitivity(): Int {
    return Settings.Secure.getIntForUser(
        contentResolver,
        QUICK_TAP_SENSITIVITY_SETTING,
        resources.getInteger(R.integer.default_sensitivity),
        UserHandle.USER_CURRENT,
    ).coerceIn(0, 10)
}

fun SharedPreferences.getHapticIntensity(context: Context): Int {
    return getInt(
        context.getString(R.string.pref_key_haptic_intensity),
        context.resources.getInteger(R.integer.default_haptic_intensity),
    )
}

fun Context.getQuickTapAction(): Action =
    Action.fromSettings(
        contentResolver,
        LineageSettings.System.KEY_QUICK_TAP_ACTION,
        QUICK_TAP_DEFAULT_ACTION,
    )
