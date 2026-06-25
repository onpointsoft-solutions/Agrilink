package com.agrilink.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.agrilink.app.utils.Constants
import com.google.firebase.database.FirebaseDatabase

/**
 * AgriLinkApp is the Application class.
 * Initializes Firebase Offline Persistence and creates the notification channel.
 */
class AgriLinkApp : Application() {

    override fun onCreate() {
        super.onCreate()

        // Enable Firebase Realtime Database offline persistence
        // This allows data to be available even without internet connection
        FirebaseDatabase.getInstance().setPersistenceEnabled(true)

        // Create notification channel for Android 8.0+
        createNotificationChannel()
    }

    /**
     * Creates the default notification channel for FCM push notifications.
     * Required for Android 8.0 (API 26) and above.
     */
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                Constants.NOTIFICATION_CHANNEL_ID,
                Constants.NOTIFICATION_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "AgriLink booking and service notifications"
                enableVibration(true)
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}
