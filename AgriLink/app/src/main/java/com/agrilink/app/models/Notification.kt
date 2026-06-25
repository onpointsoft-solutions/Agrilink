package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Notification model for in-app notifications stored in Firebase.
 */
@Parcelize
data class Notification(
    val notificationId: String = "",
    val userId: String = "",            // recipient uid
    val title: String = "",
    val message: String = "",
    val type: String = "",              // booking_submitted, booking_accepted, etc.
    val bookingId: String = "",
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

/**
 * Notification type constants.
 */
object NotificationType {
    const val BOOKING_SUBMITTED = "booking_submitted"
    const val BOOKING_ACCEPTED = "booking_accepted"
    const val BOOKING_REJECTED = "booking_rejected"
    const val JOB_STARTED = "job_started"
    const val JOB_COMPLETED = "job_completed"
    const val NEW_BOOKING_AVAILABLE = "new_booking_available"
    const val BOOKING_CANCELLED = "booking_cancelled"
    const val REVIEW_RECEIVED = "review_received"
}
