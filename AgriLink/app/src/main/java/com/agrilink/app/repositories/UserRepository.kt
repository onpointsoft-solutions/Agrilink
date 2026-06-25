package com.agrilink.app.repositories

import android.net.Uri
import com.agrilink.app.models.User
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

/**
 * UserRepository handles user profile management operations.
 * Update profile, upload profile image, fetch user details.
 */
class UserRepository {

    private val database = FirebaseDatabase.getInstance().reference
    private val storage = FirebaseStorage.getInstance().reference

    /**
     * Updates user profile data in Firebase Realtime Database.
     */
    suspend fun updateProfile(user: User): Resource<User> {
        return try {
            val updates = mapOf(
                "fullName" to user.fullName,
                "phone" to user.phone,
                "county" to user.county,
                "profileImage" to user.profileImage
            )
            // Update in main Users node
            database.child(Constants.DB_USERS).child(user.uid).updateChildren(updates).await()

            // Update in role-specific node as well
            val roleNode = when (user.role) {
                Constants.ROLE_FARMER -> Constants.DB_FARMERS
                Constants.ROLE_OWNER -> Constants.DB_OWNERS
                else -> Constants.DB_USERS
            }
            database.child(roleNode).child(user.uid).updateChildren(updates).await()

            Resource.Success(user)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update profile")
        }
    }

    /**
     * Uploads a profile image to Firebase Storage and returns the download URL.
     */
    suspend fun uploadProfileImage(uid: String, imageUri: Uri): Resource<String> {
        return try {
            val imageRef = storage.child("${Constants.STORAGE_PROFILE_IMAGES}/$uid.jpg")
            imageRef.putFile(imageUri).await()
            val downloadUrl = imageRef.downloadUrl.await().toString()

            // Update profileImage field in database
            database.child(Constants.DB_USERS).child(uid)
                .child("profileImage").setValue(downloadUrl).await()

            Resource.Success(downloadUrl)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to upload image")
        }
    }

    /**
     * Fetches a user by their UID.
     */
    suspend fun getUserById(uid: String): Resource<User> {
        return try {
            val snapshot = database.child(Constants.DB_USERS).child(uid).get().await()
            val user = snapshot.getValue(User::class.java)
                ?: return Resource.Error("User not found")
            Resource.Success(user)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load user")
        }
    }

    /**
     * Admin: Fetches all users from the database.
     */
    suspend fun getAllUsers(): Resource<List<User>> {
        return try {
            val snapshot = database.child(Constants.DB_USERS).get().await()
            val users = mutableListOf<User>()
            snapshot.children.forEach { child ->
                child.getValue(User::class.java)?.let { users.add(it) }
            }
            Resource.Success(users)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load users")
        }
    }

    /**
     * Admin: Suspends or un-suspends a user account.
     */
    suspend fun setUserSuspended(uid: String, suspended: Boolean): Resource<Boolean> {
        return try {
            database.child(Constants.DB_USERS).child(uid)
                .child("isSuspended").setValue(suspended).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Operation failed")
        }
    }

    /**
     * Adds or removes a tractor from the farmer's favorites list.
     */
    suspend fun toggleFavorite(userId: String, tractorId: String, isFavorite: Boolean): Resource<Boolean> {
        return try {
            val ref = database.child(Constants.DB_FAVORITES).child(userId).child(tractorId)
            if (isFavorite) {
                ref.setValue(true).await()
            } else {
                ref.removeValue().await()
            }
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update favorites")
        }
    }

    /**
     * Fetches the farmer's list of favorite tractor IDs.
     */
    suspend fun getFavorites(userId: String): Resource<List<String>> {
        return try {
            val snapshot = database.child(Constants.DB_FAVORITES).child(userId).get().await()
            val favorites = snapshot.children.mapNotNull { it.key }
            Resource.Success(favorites)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load favorites")
        }
    }
}
