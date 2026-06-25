package com.agrilink.app.notifications

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.agrilink.app.R
import com.agrilink.app.activities.FarmerMainActivity
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * Firebase Cloud Messaging service for handling push notifications.
 * Receives messages and displays them as system notifications.
 */
class AgriLinkFirebaseMessagingService : FirebaseMessagingService() {

    /**
     * Called when a new FCM token is generated (on first run or token refresh).
     * Saves the new token to Firebase under the current user's profile.
     */
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        val prefManager = PreferenceManager(applicationContext)
        prefManager.fcmToken = token

        // If the user is logged in, update the token in the database
        val userId = prefManager.userId
        if (userId.isNotEmpty()) {
            FirebaseDatabase.getInstance().reference
                .child(Constants.DB_USERS)
                .child(userId)
                .child("fcmToken")
                .setValue(token)
        }
    }

    /**
     * Called when a push notification is received while the app is in the foreground.
     * Builds and displays the notification.
     */
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        val title = remoteMessage.notification?.title
            ?: remoteMessage.data["title"] ?: "AgriLink"
        val body = remoteMessage.notification?.body
            ?: remoteMessage.data["message"] ?: ""
        val bookingId = remoteMessage.data["bookingId"] ?: ""

        showNotification(title, body, bookingId)
    }

    /**
     * Builds and displays a system notification using NotificationCompat.
     */
    private fun showNotification(title: String, body: String, bookingId: String) {
        val prefManager = PreferenceManager(applicationContext)

        // Determine which activity to open based on user role
        val intent = when (prefManager.userRole) {
            Constants.ROLE_FARMER -> Intent(this, FarmerMainActivity::class.java)
            else -> Intent(this, FarmerMainActivity::class.java)
        }.apply {
            putExtra(Constants.EXTRA_BOOKING_ID, bookingId)
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }

        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this, Constants.NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setColor(getColor(R.color.primary_green))
            .build()

        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(System.currentTimeMillis().toInt(), notification)
    }
}
