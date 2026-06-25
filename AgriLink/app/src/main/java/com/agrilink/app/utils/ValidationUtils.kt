package com.agrilink.app.utils

import com.google.android.material.textfield.TextInputLayout

/**
 * Utility class for input validation across all forms in AgriLink.
 */
object ValidationUtils {

    /**
     * Validates a required field and shows error on TextInputLayout.
     * Returns true if valid.
     */
    fun validateRequired(layout: TextInputLayout, value: String, fieldName: String): Boolean {
        return if (value.isBlank()) {
            layout.error = "$fieldName is required"
            false
        } else {
            layout.error = null
            true
        }
    }

    /**
     * Validates email format.
     */
    fun validateEmail(layout: TextInputLayout, email: String): Boolean {
        return when {
            email.isBlank() -> {
                layout.error = "Email is required"
                false
            }
            !email.isValidEmail() -> {
                layout.error = "Enter a valid email address"
                false
            }
            else -> {
                layout.error = null
                true
            }
        }
    }

    /**
     * Validates password strength.
     */
    fun validatePassword(layout: TextInputLayout, password: String): Boolean {
        return when {
            password.isBlank() -> {
                layout.error = "Password is required"
                false
            }
            password.length < 6 -> {
                layout.error = "Password must be at least 6 characters"
                false
            }
            else -> {
                layout.error = null
                true
            }
        }
    }

    /**
     * Validates that two passwords match.
     */
    fun validatePasswordMatch(
        layout: TextInputLayout,
        password: String,
        confirmPassword: String
    ): Boolean {
        return if (password != confirmPassword) {
            layout.error = "Passwords do not match"
            false
        } else {
            layout.error = null
            true
        }
    }

    /**
     * Validates phone number format.
     */
    fun validatePhone(layout: TextInputLayout, phone: String): Boolean {
        return when {
            phone.isBlank() -> {
                layout.error = "Phone number is required"
                false
            }
            !phone.isValidPhone() -> {
                layout.error = "Enter a valid phone number"
                false
            }
            else -> {
                layout.error = null
                true
            }
        }
    }

    /**
     * Validates a numeric value greater than zero.
     */
    fun validatePositiveNumber(layout: TextInputLayout, value: String, fieldName: String): Boolean {
        return when {
            value.isBlank() -> {
                layout.error = "$fieldName is required"
                false
            }
            value.toDoubleOrNull() == null -> {
                layout.error = "Enter a valid number"
                false
            }
            value.toDouble() <= 0 -> {
                layout.error = "$fieldName must be greater than 0"
                false
            }
            else -> {
                layout.error = null
                true
            }
        }
    }
}
