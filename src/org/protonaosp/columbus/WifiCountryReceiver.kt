/*
 * SPDX-FileCopyrightText: murikbmx
 * SPDX-License-Identifier: Apache-2.0
 */

package org.protonaosp.columbus

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.wifi.WifiManager
import android.util.Log

/**
 * Overrides the Wi-Fi country code with one where 5 GHz and 6 GHz hotspots and the Wi-Fi repeater
 * are allowed. The override doesn't survive a reboot, so it is set on every boot.
 */
class WifiCountryReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_LOCKED_BOOT_COMPLETED) return
        try {
            context.getSystemService(WifiManager::class.java)?.setOverrideCountryCode("GB")
        } catch (e: RuntimeException) {
            Log.e("WifiCountryReceiver", "Failed to override the Wi-Fi country code", e)
        }
    }
}
