package com.agrilink.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.Review
import com.agrilink.app.repositories.ReviewRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * ReviewViewModel manages rating and review operations.
 */
class ReviewViewModel : ViewModel() {

    private val reviewRepository = ReviewRepository()

    private val _submitReviewState = MutableLiveData<Resource<Boolean>>()
    val submitReviewState: LiveData<Resource<Boolean>> = _submitReviewState

    /**
     * Returns a real-time LiveData stream of reviews for a tractor.
     */
    fun getTractorReviews(tractorId: String) =
        reviewRepository.getTractorReviews(tractorId).asLiveData()

    /**
     * Returns a real-time LiveData stream of all reviews for an owner.
     */
    fun getOwnerReviews(ownerId: String) =
        reviewRepository.getOwnerReviews(ownerId).asLiveData()

    /**
     * Submits a new review and automatically recalculates average rating.
     */
    fun submitReview(review: Review) {
        _submitReviewState.value = Resource.Loading
        viewModelScope.launch {
            _submitReviewState.value = reviewRepository.submitReview(review)
        }
    }
}
