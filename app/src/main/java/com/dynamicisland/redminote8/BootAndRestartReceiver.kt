package com.dynamicisland.redminote8

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings
import androidx.core.content.ContextCompat

class BootAndRestartReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val cfg = IslandConfig.load(context)
        if (cfg.enabled && Settings.canDrawOverlays(context) && !DynamicIslandService.isRunning) {
            try {
                ContextCompat.startForegroundService(context, Intent(context, DynamicIslandService::class.java))
            } catch (_: Exception) {
            }
        }
    }
}
