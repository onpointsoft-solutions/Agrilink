package com.agrilink.app.repositories

import com.agrilink.app.models.Review
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * ReviewRepository manages all review-related Firebase operations.
 * Submit reviews and recalculate owner/tractor ratings automatically.
 */
class ReviewRepository {

    private val database = FirebaseDatabase.getInstance().reference
    private val tractorRepository = TractorRepository()

    /**
     * Submits a new review and recalculates the tractor's average rating.
     */
    suspend fun submitReview(review: Review): Resource<Boolean> {
        return try {
            // Generate review ID
            val reviewId = database.child(Constants.DB_REVIEWS).push().key
                ?: return Resource.Error("Failed to generate review ID")

            val newReview = review.copy(reviewId = reviewId)

            // Save the review to Firebase
            database.child(Constants.DB_REVIEWS).child(reviewId).setValue(newReview).await()

            // Recalculate and update tractor's average rating
            recalculateTractorRating(review.tractorId)

            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to submit review")
        }
    }

    /**
     * Fetches all reviews for a specific tractor.
     */
    fun getTractorReviews(tractorId: String): Flow<Resource<List<Review>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val reviews = snapshot.children
                    .mapNotNull { it.getValue(Review::class.java) }
                    .filter { it.tractorId == tractorId }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(reviews))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_REVIEWS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Fetches reviews for all tractors owned by a specific owner.
     */
    fun getOwnerReviews(ownerId: String): Flow<Resource<List<Review>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val reviews = snapshot.children
                    .mapNotNull { it.getValue(Review::class.java) }
                    .filter { it.ownerId == ownerId }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(reviews))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_REVIEWS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Recalculates and updates the average rating for a tractor
     * by reading all existing reviews for that tractor.
     */
    private suspend fun recalculateTractorRating(tractorId: String) {
        try {
            val snapshot = database.child(Constants.DB_REVIEWS).get().await()
            val tractorReviews = snapshot.children
                .mapNotNull { it.getValue(Review::class.java) }
                .filter { it.tractorId == tractorId }

            if (tractorReviews.isNotEmpty()) {
                val avgRating = tractorReviews.map { it.rating }.average().toFloat()
                tractorRepository.updateTractorRating(tractorId, avgRating, tractorReviews.size)
            }
        } catch (_: Exception) { }
    }
}
