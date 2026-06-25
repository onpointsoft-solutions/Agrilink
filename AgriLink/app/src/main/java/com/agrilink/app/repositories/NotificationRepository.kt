package com.agrilink.app.repositories

import com.agrilink.app.models.Notification
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * NotificationRepository manages in-app notifications stored in Firebase.
 * Notifications are written here; FCM handles push delivery separately.
 */
class NotificationRepository {

    private val database = FirebaseDatabase.getInstance().reference

    /**
     * Creates a new notification for a user in the database.
     */
    suspend fun sendNotification(notification: Notification): Resource<Boolean> {
        return try {
            val notifId = database.child(Constants.DB_NOTIFICATIONS)
                .child(notification.userId).push().key
                ?: return Resource.Error("Failed to generate notification ID")

            val newNotif = notification.copy(notificationId = notifId)
            database.child(Constants.DB_NOTIFICATIONS)
                .child(notification.userId)
                .child(notifId)
                .setValue(newNotif).await()

            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to send notification")
        }
    }

    /**
     * Real-time listener for a user's notifications.
     */
    fun getUserNotifications(userId: String): Flow<Resource<List<Notification>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val notifications = snapshot.children
                    .mapNotNull { it.getValue(Notification::class.java) }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(notifications))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_NOTIFICATIONS).child(userId)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Marks a single notification as read.
     */
    suspend fun markAsRead(userId: String, notificationId: String): Resource<Boolean> {
        return try {
            database.child(Constants.DB_NOTIFICATIONS)
                .child(userId).child(notificationId)
                .child("isRead").setValue(true).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to mark notification as read")
        }
    }

    /**
     * Marks all notifications for a user as read.
     */
    suspend fun markAllAsRead(userId: String): Resource<Boolean> {
        return try {
            val snapshot = database.child(Constants.DB_NOTIFICATIONS).child(userId).get().await()
            snapshot.children.forEach { child ->
                child.ref.child("isRead").setValue(true)
            }
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to mark all as read")
        }
    }

    /**
     * Deletes a specific notification.
     */
    suspend fun deleteNotification(userId: String, notificationId: String): Resource<Boolean> {
        return try {
            database.child(Constants.DB_NOTIFICATIONS)
                .child(userId).child(notificationId).removeValue().await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to delete notification")
        }
    }

    /**
     * Gets the count of unread notifications for a user.
     */
    suspend fun getUnreadCount(userId: String): Int {
        return try {
            val snapshot = database.child(Constants.DB_NOTIFICATIONS).child(userId).get().await()
            snapshot.children.count { child ->
                child.getValue(Notification::class.java)?.isRead == false
            }
        } catch (_: Exception) { 0 }
    }
}
