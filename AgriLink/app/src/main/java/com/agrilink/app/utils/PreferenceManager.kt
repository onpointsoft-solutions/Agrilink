package com.agrilink.app.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * PreferenceManager handles all SharedPreferences operations for AgriLink.
 * Stores session data like userId, role, and onboarding state.
 */
class PreferenceManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE)

    // -------- User Session --------

    var userId: String
        get() = prefs.getString(Constants.PREF_USER_ID, "") ?: ""
        set(value) = prefs.edit().putString(Constants.PREF_USER_ID, value).apply()

    var userRole: String
        get() = prefs.getString(Constants.PREF_USER_ROLE, "") ?: ""
        set(value) = prefs.edit().putString(Constants.PREF_USER_ROLE, value).apply()

    var fcmToken: String
        get() = prefs.getString(Constants.PREF_FCM_TOKEN, "") ?: ""
        set(value) = prefs.edit().putString(Constants.PREF_FCM_TOKEN, value).apply()

    // -------- Onboarding --------

    var isOnboardingDone: Boolean
        get() = prefs.getBoolean(Constants.PREF_ONBOARDING_DONE, false)
        set(value) = prefs.edit().putBoolean(Constants.PREF_ONBOARDING_DONE, value).apply()

    // -------- Session Management --------

    fun isLoggedIn(): Boolean = userId.isNotEmpty()

    fun isFarmer(): Boolean = userRole == Constants.ROLE_FARMER

    fun isOwner(): Boolean = userRole == Constants.ROLE_OWNER

    fun isAdmin(): Boolean = userRole == Constants.ROLE_ADMIN

    /**
     * Clears all user session data on logout.
     */
    fun clearSession() {
        prefs.edit()
            .remove(Constants.PREF_USER_ID)
            .remove(Constants.PREF_USER_ROLE)
            .apply()
    }

    /**
     * Clears all preferences (full reset).
     */
    fun clearAll() = prefs.edit().clear().apply()
}
