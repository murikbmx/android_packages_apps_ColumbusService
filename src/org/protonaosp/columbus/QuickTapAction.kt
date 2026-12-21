/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.protonaosp.columbus

import android.content.ContentResolver
import android.os.UserHandle
import android.provider.Settings

/*
 * Quick Tap constants that came from lineage-sdk (LineageSettings, lineageos.content.Intent and
 * DeviceKeysConstants), which GrapheneOS doesn't have. The setting and broadcast names are kept,
 * so PhoneWindowManager and Settings in frameworks/base and packages/apps/Settings use the same.
 */

/** Settings.System: action of the Quick Tap gesture, the ordinal of an [Action]. */
const val KEY_QUICK_TAP_ACTION = "key_quick_tap_action"

/** Broadcast to the system (android) when the back of the phone is double tapped. */
const val ACTION_QUICK_TAP = "lineageos.intent.action.QUICK_TAP"

/** Int extra of [ACTION_QUICK_TAP]: the predefined VibrationEffect id to play. */
const val EXTRA_QUICK_TAP_HAPTIC_EFFECT = "lineageos.intent.extra.QUICK_TAP_HAPTIC_EFFECT"

/**
 * Key actions. The order must match the values of KEY_QUICK_TAP_ACTION (the same as the
 * other LineageOS key actions, see DeviceKeysConstants.Action).
 */
enum class Action {
    NOTHING,
    MENU,
    APP_SWITCH,
    SEARCH,
    VOICE_SEARCH,
    IN_APP_SEARCH,
    LAUNCH_CAMERA,
    SLEEP,
    LAST_APP,
    SPLIT_SCREEN,
    KILL_APP,
    PLAY_PAUSE_MUSIC,
    SCREENSHOT,
    PARTIAL_SCREENSHOT,
    CYCLE_RINGER_MODE;

    companion object {
        fun fromIntSafe(id: Int): Action = values().getOrElse(id) { NOTHING }

        fun fromSettings(cr: ContentResolver, setting: String, def: Action): Action =
            fromIntSafe(
                Settings.System.getIntForUser(cr, setting, def.ordinal, UserHandle.USER_CURRENT)
            )
    }
}

/** Action of the Quick Tap gesture when KEY_QUICK_TAP_ACTION is unset. */
val QUICK_TAP_DEFAULT_ACTION = Action.NOTHING

/** Whether the Quick Tap gesture can perform [action] while the screen is off. */
fun canQuickTapRunWithScreenOff(action: Action): Boolean =
    when (action) {
        Action.PLAY_PAUSE_MUSIC,
        Action.CYCLE_RINGER_MODE,
        Action.SLEEP,
        Action.LAUNCH_CAMERA -> true
        else -> false
    }
