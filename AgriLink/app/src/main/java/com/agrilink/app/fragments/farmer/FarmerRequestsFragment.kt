package com.agrilink.app.fragments.farmer

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.BookingAdapter
import com.agrilink.app.databinding.FragmentFarmerRequestsBinding
import com.agrilink.app.models.Booking
import com.agrilink.app.models.BookingStatus
import com.agrilink.app.models.Notification
import com.agrilink.app.models.NotificationType
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.NotificationViewModel
import com.agrilink.app.viewmodels.ReviewViewModel

/**
 * FarmerRequestsFragment shows all of the farmer's booking requests.
 * Filtered by status tabs: All, Active, Completed, Cancelled.
 * Farmers can cancel pending bookings and rate completed ones.
 */
class FarmerRequestsFragment : Fragment() {

    private var _binding: FragmentFarmerRequestsBinding? = null
    private val binding get() = _binding!!

    private val bookingViewModel: BookingViewModel by viewModels()
    private val notificationViewModel: NotificationViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var bookingAdapter: BookingAdapter
    private var allBookings = listOf<Booking>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFarmerRequestsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        setupRecyclerView()
        setupTabFilter()
        observeBookings()
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter(
            isFarmerView = true,
            onCancelClick = { booking -> showCancelDialog(booking) },
            onRateClick = { booking -> showRatingDialog(booking) },
            onChatClick = { booking -> openChat(booking) }
        )
        binding.rvRequests.apply {
            adapter = bookingAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    /**
     * Sets up the filter tab buttons: All, Active, Completed.
     */
    private fun setupTabFilter() {
        binding.chipAll.setOnClickListener { filterBookings("all") }
        binding.chipActive.setOnClickListener { filterBookings("active") }
        binding.chipCompleted.setOnClickListener { filterBookings("completed") }
        binding.chipCancelled.setOnClickListener { filterBookings("cancelled") }
    }

    private fun filterBookings(filter: String) {
        val filtered = when (filter) {
            "active" -> allBookings.filter {
                it.status in listOf(BookingStatus.PENDING, BookingStatus.ACCEPTED,
                    BookingStatus.ASSIGNED, BookingStatus.IN_PROGRESS)
            }
            "completed" -> allBookings.filter {
                it.status in listOf(BookingStatus.COMPLETED, BookingStatus.RATED)
            }
            "cancelled" -> allBookings.filter {
                it.status in listOf(BookingStatus.CANCELLED, BookingStatus.REJECTED)
            }
            else -> allBookings
        }
        bookingAdapter.submitList(filtered)
        toggleEmptyState(filtered.isEmpty())
    }

    private fun observeBookings() {
        bookingViewModel.getFarmerBookings(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    allBookings = resource.data
                    bookingAdapter.submitList(allBookings)
                    toggleEmptyState(allBookings.isEmpty())
                }
                is Resource.Error -> binding.progressBar.hide()
            }
        }
    }

    private fun toggleEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            binding.tvEmpty.show()
            binding.rvRequests.hide()
        } else {
            binding.tvEmpty.hide()
            binding.rvRequests.show()
        }
    }

    /**
     * Shows a confirmation dialog before cancelling a booking.
     */
    private fun showCancelDialog(booking: Booking) {
        AlertDialog.Builder(requireContext())
            .setTitle("Cancel Booking")
            .setMessage("Are you sure you want to cancel this booking?")
            .setPositiveButton("Cancel Booking") { _, _ ->
                bookingViewModel.cancelBooking(booking.bookingId)
                // Notify owner
                notificationViewModel.sendNotification(
                    Notification(
                        userId = booking.ownerId,
                        title = "Booking Cancelled",
                        message = "${booking.farmerName} has cancelled their booking for ${booking.tractorName}",
                        type = NotificationType.BOOKING_CANCELLED,
                        bookingId = booking.bookingId
                    )
                )
            }
            .setNegativeButton("Keep", null)
            .show()
    }

    /**
     * Shows the rating dialog for completed bookings.
     */
    private fun showRatingDialog(booking: Booking) {
        val fragmentManager = parentFragmentManager
        val dialog = RatingDialogFragment.newInstance(booking)
        dialog.show(fragmentManager, "RatingDialog")
    }

    private fun openChat(booking: Booking) {
        val intent = Intent(requireContext(), com.agrilink.app.activities.ChatActivity::class.java).apply {
            putExtra(com.agrilink.app.utils.Constants.EXTRA_OWNER_ID, booking.ownerId)
            putExtra("owner_name", booking.ownerName)
            putExtra("booking_id", booking.bookingId)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
