package com.agrilink.app.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * User model representing any user in the AgriLink system.
 * Role can be: "farmer", "owner", or "admin"
 */
@Parcelize
data class User(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = "",          // "farmer", "owner", "admin"
    val county: String = "",
    val profileImage: String = "",
    val fcmToken: String = "",
    val isVerified: Boolean = false,
    val isSuspended: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable
