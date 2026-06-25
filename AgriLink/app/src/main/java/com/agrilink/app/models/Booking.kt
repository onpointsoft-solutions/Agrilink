package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Booking model representing a tractor service request.
 * Status flow: pending → accepted → assigned → in_progress → completed → rated
 */
@Parcelize
data class Booking(
    val bookingId: String = "",
    val farmerId: String = "",
    val farmerName: String = "",
    val farmerPhone: String = "",
    val tractorId: String = "",
    val tractorName: String = "",
    val ownerId: String = "",
    val ownerName: String = "",
    val serviceType: String = "",       // Ploughing, Harrowing, Planting, etc.
    val farmSize: Double = 0.0,         // in acres
    val county: String = "",
    val village: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val preferredDate: String = "",
    val description: String = "",
    val status: String = BookingStatus.PENDING,
    val totalAmount: Double = 0.0,
    val isRated: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable

/**
 * Booking status constants to maintain consistency across the app.
 */
object BookingStatus {
    const val PENDING = "pending"
    const val ACCEPTED = "accepted"
    const val ASSIGNED = "assigned"
    const val IN_PROGRESS = "in_progress"
    const val COMPLETED = "completed"
    const val CANCELLED = "cancelled"
    const val RATED = "rated"
    const val REJECTED = "rejected"
}
