package com.example.mindful

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class NotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        NotificationHelper.createNotificationChannel(context)
        // Roll no 68 -> 68 % 3 = 2
        val message = when (68 % 3) {
            0 -> "Review your saved notes today"
            1 -> "Time to read your notes"
            else -> "Check your notes and stay prepared"
        }
        NotificationHelper.showNotification(context, 1001, "Reminder", message)
    }
}
