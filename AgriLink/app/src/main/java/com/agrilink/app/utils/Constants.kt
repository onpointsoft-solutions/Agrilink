package com.agrilink.app.utils

/**
 * App-wide constants used throughout AgriLink.
 */
object Constants {

    // Firebase Realtime Database nodes
    const val DB_USERS = "Users"
    const val DB_FARMERS = "Farmers"
    const val DB_OWNERS = "Owners"
    const val DB_TRACTORS = "Tractors"
    const val DB_BOOKINGS = "Bookings"
    const val DB_NOTIFICATIONS = "Notifications"
    const val DB_REVIEWS = "Reviews"
    const val DB_CHATS = "Chats"
    const val DB_CHAT_ROOMS = "ChatRooms"
    const val DB_SETTINGS = "Settings"
    const val DB_FAVORITES = "Favorites"

    // Firebase Storage folders
    const val STORAGE_PROFILE_IMAGES = "profile_images"
    const val STORAGE_TRACTOR_IMAGES = "tractor_images"
    const val STORAGE_DOCUMENTS = "documents"
    const val STORAGE_CHAT_IMAGES = "chat_images"

    // User roles
    const val ROLE_FARMER = "farmer"
    const val ROLE_OWNER = "owner"
    const val ROLE_ADMIN = "admin"

    // SharedPreferences keys
    const val PREF_NAME = "agrilink_prefs"
    const val PREF_USER_ID = "user_id"
    const val PREF_USER_ROLE = "user_role"
    const val PREF_ONBOARDING_DONE = "onboarding_done"
    const val PREF_FCM_TOKEN = "fcm_token"

    // Intent extras
    const val EXTRA_TRACTOR_ID = "tractor_id"
    const val EXTRA_BOOKING_ID = "booking_id"
    const val EXTRA_USER_ID = "user_id"
    const val EXTRA_CHAT_ID = "chat_id"
    const val EXTRA_OWNER_ID = "owner_id"
    const val EXTRA_TRACTOR = "tractor"
    const val EXTRA_BOOKING = "booking"

    // Service types
    val SERVICE_TYPES = listOf(
        "Ploughing", "Harrowing", "Planting", "Ridging",
        "Spraying", "Harvesting", "Land Leveling", "Other"
    )

    // Counties (Kenya)
    val COUNTIES = listOf(
        "Baringo", "Bomet", "Bungoma", "Busia", "Elgeyo-Marakwet",
        "Embu", "Garissa", "Homa Bay", "Isiolo", "Kajiado",
        "Kakamega", "Kericho", "Kiambu", "Kilifi", "Kirinyaga",
        "Kisii", "Kisumu", "Kitui", "Kwale", "Laikipia",
        "Lamu", "Machakos", "Makueni", "Mandera", "Marsabit",
        "Meru", "Migori", "Mombasa", "Murang'a", "Nairobi",
        "Nakuru", "Nandi", "Narok", "Nyamira", "Nyandarua",
        "Nyeri", "Samburu", "Siaya", "Taita-Taveta", "Tana River",
        "Tharaka-Nithi", "Trans-Nzoia", "Turkana", "Uasin Gishu",
        "Vihiga", "Wajir", "West Pokot"
    )

    // Tractor types
    val TRACTOR_TYPES = listOf(
        "Ploughing Tractor", "Harrowing Tractor", "Multi-purpose Tractor",
        "Mini Tractor", "Heavy Duty Tractor", "4WD Tractor"
    )

    // Notification channel
    const val NOTIFICATION_CHANNEL_ID = "agrilink_notifications"
    const val NOTIFICATION_CHANNEL_NAME = "AgriLink Notifications"

    // Request codes
    const val REQUEST_IMAGE_PICK = 1001
    const val REQUEST_CAMERA = 1002
    const val REQUEST_LOCATION_PERMISSION = 1003
}
