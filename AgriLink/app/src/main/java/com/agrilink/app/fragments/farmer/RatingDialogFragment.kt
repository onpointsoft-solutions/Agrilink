package com.agrilink.app.fragments.farmer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.agrilink.app.databinding.DialogRatingBinding
import com.agrilink.app.models.Booking
import com.agrilink.app.models.Notification
import com.agrilink.app.models.NotificationType
import com.agrilink.app.models.Review
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.NotificationViewModel
import com.agrilink.app.viewmodels.ReviewViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * RatingDialogFragment is a bottom sheet dialog that allows a farmer
 * to rate and review a completed tractor service.
 */
class RatingDialogFragment : BottomSheetDialogFragment() {

    private var _binding: DialogRatingBinding? = null
    private val binding get() = _binding!!

    private val reviewViewModel: ReviewViewModel by viewModels()
    private val bookingViewModel: BookingViewModel by viewModels()
    private val notificationViewModel: NotificationViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager

    private lateinit var booking: Booking

    companion object {
        fun newInstance(booking: Booking): RatingDialogFragment {
            return RatingDialogFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(Constants.EXTRA_BOOKING, booking)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = DialogRatingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        @Suppress("DEPRECATION")
        booking = arguments?.getParcelable(Constants.EXTRA_BOOKING)!!

        binding.tvTractorName.text = booking.tractorName
        binding.tvOwnerName.text = "Owner: ${booking.ownerName}"

        binding.btnSubmitReview.setOnClickListener {
            submitReview()
        }

        observeViewModel()
    }

    private fun submitReview() {
        val rating = binding.ratingBar.rating
        if (rating == 0f) {
            binding.root.showSnackbar("Please select a rating")
            return
        }

        val review = Review(
            bookingId = booking.bookingId,
            farmerId = prefManager.userId,
            farmerName = booking.farmerName,
            tractorId = booking.tractorId,
            ownerId = booking.ownerId,
            rating = rating,
            comment = binding.etReview.text.toString().trim()
        )
        reviewViewModel.submitReview(review)
    }

    private fun observeViewModel() {
        reviewViewModel.submitReviewState.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Success -> {
                    // Mark the booking as rated
                    bookingViewModel.markBookingAsRated(booking.bookingId)
                    // Notify the owner
                    notificationViewModel.sendNotification(
                        Notification(
                            userId = booking.ownerId,
                            title = "New Review Received",
                            message = "${booking.farmerName} rated your service ${binding.ratingBar.rating} stars",
                            type = NotificationType.REVIEW_RECEIVED,
                            bookingId = booking.bookingId
                        )
                    )
                    dismiss()
                }
                is Resource.Error -> {
                    binding.root.showSnackbar(resource.message)
                }
                else -> {}
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
