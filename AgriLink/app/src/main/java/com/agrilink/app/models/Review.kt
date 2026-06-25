package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Review model submitted by a farmer after a completed booking.
 */
@Parcelize
data class Review(
    val reviewId: String = "",
    val bookingId: String = "",
    val farmerId: String = "",
    val farmerName: String = "",
    val farmerImage: String = "",
    val tractorId: String = "",
    val ownerId: String = "",
    val rating: Float = 0f,
    val comment: String = "",
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable
