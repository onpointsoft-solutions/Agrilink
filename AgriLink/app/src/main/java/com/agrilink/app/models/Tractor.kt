package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Tractor model representing a tractor listed by an owner.
 */
@Parcelize
data class Tractor(
    val tractorId: String = "",
    val ownerId: String = "",
    val ownerName: String = "",
    val tractorName: String = "",
    val registrationNumber: String = "",
    val tractorType: String = "",       // Ploughing, Harrowing, Planting, etc.
    val horsePower: Int = 0,
    val pricePerAcre: Double = 0.0,
    val pricePerHour: Double = 0.0,
    val availability: Boolean = true,
    val county: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val description: String = "",
    val imageUrl: String = "",
    val rating: Float = 0f,
    val totalRatings: Int = 0,
    val totalJobs: Int = 0,
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable
