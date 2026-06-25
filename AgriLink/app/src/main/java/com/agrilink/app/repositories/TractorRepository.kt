package com.agrilink.app.repositories

import android.net.Uri
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * TractorRepository handles all tractor-related Firebase operations.
 * CRUD operations for tractors, image upload, search and filtering.
 */
class TractorRepository {

    private val database = FirebaseDatabase.getInstance().reference
    private val storage = FirebaseStorage.getInstance().reference

    /**
     * Adds a new tractor to Firebase.
     * Returns the generated tractorId on success.
     */
    suspend fun addTractor(tractor: Tractor, imageUri: Uri?): Resource<String> {
        return try {
            // Generate a unique ID for the tractor
            val tractorId = database.child(Constants.DB_TRACTORS).push().key
                ?: return Resource.Error("Failed to generate tractor ID")

            var imageUrl = tractor.imageUrl

            // Upload tractor image if provided
            if (imageUri != null) {
                val imageRef = storage.child("${Constants.STORAGE_TRACTOR_IMAGES}/$tractorId.jpg")
                imageRef.putFile(imageUri).await()
                imageUrl = imageRef.downloadUrl.await().toString()
            }

            val newTractor = tractor.copy(tractorId = tractorId, imageUrl = imageUrl)
            database.child(Constants.DB_TRACTORS).child(tractorId).setValue(newTractor).await()

            Resource.Success(tractorId)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to add tractor")
        }
    }

    /**
     * Updates an existing tractor's information.
     */
    suspend fun updateTractor(tractor: Tractor, imageUri: Uri?): Resource<Boolean> {
        return try {
            var imageUrl = tractor.imageUrl

            // Upload new image if provided
            if (imageUri != null) {
                val imageRef = storage.child("${Constants.STORAGE_TRACTOR_IMAGES}/${tractor.tractorId}.jpg")
                imageRef.putFile(imageUri).await()
                imageUrl = imageRef.downloadUrl.await().toString()
            }

            val updatedTractor = tractor.copy(imageUrl = imageUrl)
            database.child(Constants.DB_TRACTORS).child(tractor.tractorId)
                .setValue(updatedTractor).await()

            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update tractor")
        }
    }

    /**
     * Deletes a tractor from Firebase (also removes image from Storage).
     */
    suspend fun deleteTractor(tractorId: String): Resource<Boolean> {
        return try {
            database.child(Constants.DB_TRACTORS).child(tractorId).removeValue().await()
            // Attempt to delete image — non-fatal if it doesn't exist
            try {
                storage.child("${Constants.STORAGE_TRACTOR_IMAGES}/$tractorId.jpg").delete().await()
            } catch (_: Exception) { }
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to delete tractor")
        }
    }

    /**
     * Sets a tractor's availability status.
     */
    suspend fun setAvailability(tractorId: String, available: Boolean): Resource<Boolean> {
        return try {
            database.child(Constants.DB_TRACTORS).child(tractorId)
                .child("availability").setValue(available).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update availability")
        }
    }

    /**
     * Fetches a single tractor by ID.
     */
    suspend fun getTractorById(tractorId: String): Resource<Tractor> {
        return try {
            val snapshot = database.child(Constants.DB_TRACTORS).child(tractorId).get().await()
            val tractor = snapshot.getValue(Tractor::class.java)
                ?: return Resource.Error("Tractor not found")
            Resource.Success(tractor)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load tractor")
        }
    }

    /**
     * Fetches all tractors owned by a specific owner.
     * Returns a real-time Flow for live updates.
     */
    fun getOwnerTractors(ownerId: String): Flow<Resource<List<Tractor>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tractors = snapshot.children
                    .mapNotNull { it.getValue(Tractor::class.java) }
                    .filter { it.ownerId == ownerId }
                trySend(Resource.Success(tractors))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_TRACTORS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Fetches all available tractors for farmers to browse.
     */
    fun getAllAvailableTractors(): Flow<Resource<List<Tractor>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val tractors = snapshot.children
                    .mapNotNull { it.getValue(Tractor::class.java) }
                    .filter { it.availability }
                    .sortedByDescending { it.rating }
                trySend(Resource.Success(tractors))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_TRACTORS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Searches tractors by county and/or tractor type.
     */
    suspend fun searchTractors(
        county: String = "",
        tractorType: String = "",
        maxPrice: Double = Double.MAX_VALUE,
        minRating: Float = 0f,
        availableOnly: Boolean = true
    ): Resource<List<Tractor>> {
        return try {
            val snapshot = database.child(Constants.DB_TRACTORS).get().await()
            val tractors = snapshot.children
                .mapNotNull { it.getValue(Tractor::class.java) }
                .filter { tractor ->
                    (county.isEmpty() || tractor.county.equals(county, ignoreCase = true)) &&
                    (tractorType.isEmpty() || tractor.tractorType.equals(tractorType, ignoreCase = true)) &&
                    tractor.pricePerAcre <= maxPrice &&
                    tractor.rating >= minRating &&
                    (!availableOnly || tractor.availability)
                }
                .sortedByDescending { it.rating }
            Resource.Success(tractors)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Search failed")
        }
    }

    /**
     * Updates a tractor's rating after a new review is submitted.
     */
    suspend fun updateTractorRating(tractorId: String, newRating: Float, totalRatings: Int): Resource<Boolean> {
        return try {
            val updates = mapOf(
                "rating" to newRating,
                "totalRatings" to totalRatings
            )
            database.child(Constants.DB_TRACTORS).child(tractorId).updateChildren(updates).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update rating")
        }
    }
}
