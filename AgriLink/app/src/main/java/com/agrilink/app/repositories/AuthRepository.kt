package com.agrilink.app.repositories

import com.agrilink.app.models.User
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

/**
 * AuthRepository handles all Firebase Authentication operations.
 * Login, Register, Password Reset, Email Verification, Logout.
 */
class AuthRepository {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().reference

    /**
     * Returns the currently logged-in Firebase user, or null.
     */
    val currentUser: FirebaseUser? get() = auth.currentUser

    /**
     * Registers a new user with email and password, then saves
     * the user profile to Firebase Realtime Database.
     */
    suspend fun register(user: User, password: String): Resource<User> {
        return try {
            // Create Firebase Auth account
            val result = auth.createUserWithEmailAndPassword(user.email, password).await()
            val firebaseUser = result.user ?: return Resource.Error("Registration failed")

            // Send email verification
            firebaseUser.sendEmailVerification().await()

            // Build user object with generated uid
            val newUser = user.copy(uid = firebaseUser.uid)

            // Save user to Realtime Database under Users/{uid}
            database.child(Constants.DB_USERS).child(firebaseUser.uid).setValue(newUser).await()

            // Also save under role-specific node for easy querying
            val roleNode = when (user.role) {
                Constants.ROLE_FARMER -> Constants.DB_FARMERS
                Constants.ROLE_OWNER -> Constants.DB_OWNERS
                else -> Constants.DB_USERS
            }
            database.child(roleNode).child(firebaseUser.uid).setValue(newUser).await()

            Resource.Success(newUser)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Registration failed")
        }
    }

    /**
     * Logs in user with email and password.
     */
    suspend fun login(email: String, password: String): Resource<User> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password).await()
            val firebaseUser = result.user ?: return Resource.Error("Login failed")

            // Fetch user profile from database
            val snapshot = database.child(Constants.DB_USERS)
                .child(firebaseUser.uid).get().await()

            val user = snapshot.getValue(User::class.java)
                ?: return Resource.Error("User profile not found")

            // Check if account is suspended
            if (user.isSuspended) {
                auth.signOut()
                return Resource.Error("Your account has been suspended. Contact support.")
            }

            Resource.Success(user)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Login failed")
        }
    }

    /**
     * Sends a password reset email.
     */
    suspend fun resetPassword(email: String): Resource<Boolean> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to send reset email")
        }
    }

    /**
     * Fetches the current user's profile from the database.
     */
    suspend fun getUserProfile(uid: String): Resource<User> {
        return try {
            val snapshot = database.child(Constants.DB_USERS).child(uid).get().await()
            val user = snapshot.getValue(User::class.java)
                ?: return Resource.Error("User not found")
            Resource.Success(user)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load profile")
        }
    }

    /**
     * Updates the FCM token for push notifications.
     */
    suspend fun updateFcmToken(uid: String, token: String): Resource<Boolean> {
        return try {
            database.child(Constants.DB_USERS).child(uid)
                .child("fcmToken").setValue(token).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update FCM token")
        }
    }

    /**
     * Signs the current user out.
     */
    fun logout() = auth.signOut()

    /**
     * Checks if the current user's email is verified.
     */
    fun isEmailVerified(): Boolean = auth.currentUser?.isEmailVerified ?: false

    /**
     * Resends email verification to the current user.
     */
    suspend fun resendVerificationEmail(): Resource<Boolean> {
        return try {
            auth.currentUser?.sendEmailVerification()?.await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to send verification email")
        }
    }
}
