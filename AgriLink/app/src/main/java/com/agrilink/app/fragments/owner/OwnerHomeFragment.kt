package com.agrilink.app.fragments.owner

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.BookingAdapter
import com.agrilink.app.databinding.FragmentOwnerHomeBinding
import com.agrilink.app.models.Booking
import com.agrilink.app.models.BookingStatus
import com.agrilink.app.models.Notification
import com.agrilink.app.models.NotificationType
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.formatCurrency
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.NotificationViewModel
import com.agrilink.app.viewmodels.UserViewModel

/**
 * OwnerHomeFragment is the main dashboard for tractor owners.
 * Shows pending requests, today's jobs, and total earnings summary.
 */
class OwnerHomeFragment : Fragment() {

    private var _binding: FragmentOwnerHomeBinding? = null
    private val binding get() = _binding!!

    private val bookingViewModel: BookingViewModel by viewModels()
    private val notificationViewModel: NotificationViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var pendingAdapter: BookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOwnerHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        loadOwnerName()
        setupPendingList()
        observeBookings()
    }

    private fun loadOwnerName() {
        userViewModel.loadUser(prefManager.userId)
        userViewModel.userDetail.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) {
                binding.tvWelcome.text = "Welcome, ${resource.data.fullName.split(" ").first()} 👋"
            }
        }
    }

    /**
     * Sets up the RecyclerView for pending booking requests.
     * Owners can accept or reject directly from the dashboard.
     */
    private fun setupPendingList() {
        pendingAdapter = BookingAdapter(
            isFarmerView = false,
            onAcceptClick = { booking -> acceptBooking(booking) },
            onRejectClick = { booking -> rejectBooking(booking) },
            onStartClick = { booking -> startJob(booking) },
            onCompleteClick = { booking -> completeJob(booking) },
            onChatClick = { booking -> openChat(booking) }
        )
        binding.rvPendingRequests.apply {
            adapter = pendingAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeBookings() {
        bookingViewModel.getOwnerBookings(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val bookings = resource.data

                    // Update stats cards
                    val pending = bookings.filter { it.status == BookingStatus.PENDING }
                    val active = bookings.filter {
                        it.status in listOf(BookingStatus.ACCEPTED, BookingStatus.ASSIGNED, BookingStatus.IN_PROGRESS)
                    }
                    val completed = bookings.filter {
                        it.status in listOf(BookingStatus.COMPLETED, BookingStatus.RATED)
                    }
                    val earnings = completed.sumOf { it.totalAmount }

                    binding.tvPendingCount.text = pending.size.toString()
                    binding.tvActiveCount.text = active.size.toString()
                    binding.tvCompletedCount.text = completed.size.toString()
                    binding.tvEarnings.text = earnings.formatCurrency()

                    // Show pending requests in list
                    pendingAdapter.submitList(pending)
                    if (pending.isEmpty()) {
                        binding.tvNoPending.show()
                        binding.rvPendingRequests.hide()
                    } else {
                        binding.tvNoPending.hide()
                        binding.rvPendingRequests.show()
                    }
                }
                is Resource.Error -> binding.progressBar.hide()
            }
        }
    }

    private fun acceptBooking(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.ACCEPTED)
        // Notify farmer
        notificationViewModel.sendNotification(
            Notification(
                userId = booking.farmerId,
                title = "Booking Accepted! 🎉",
                message = "Your booking for ${booking.tractorName} has been accepted by ${booking.ownerName}",
                type = NotificationType.BOOKING_ACCEPTED,
                bookingId = booking.bookingId
            )
        )
    }

    private fun rejectBooking(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.REJECTED)
        // Notify farmer
        notificationViewModel.sendNotification(
            Notification(
                userId = booking.farmerId,
                title = "Booking Update",
                message = "Your booking for ${booking.tractorName} could not be fulfilled at this time.",
                type = NotificationType.BOOKING_REJECTED,
                bookingId = booking.bookingId
            )
        )
    }

    private fun startJob(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.IN_PROGRESS)
        notificationViewModel.sendNotification(
            Notification(
                userId = booking.farmerId,
                title = "Work Started!",
                message = "${booking.ownerName} has started working on your farm.",
                type = NotificationType.JOB_STARTED,
                bookingId = booking.bookingId
            )
        )
    }

    private fun completeJob(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.COMPLETED)
        notificationViewModel.sendNotification(
            Notification(
                userId = booking.farmerId,
                title = "Job Completed ✅",
                message = "Work on your farm has been completed. Please rate the service.",
                type = NotificationType.JOB_COMPLETED,
                bookingId = booking.bookingId
            )
        )
    }

    private fun openChat(booking: Booking) {
        val intent = Intent(requireContext(), com.agrilink.app.activities.ChatActivity::class.java).apply {
            putExtra(com.agrilink.app.utils.Constants.EXTRA_OWNER_ID, booking.farmerId)
            putExtra("owner_name", booking.farmerName)
            putExtra("booking_id", booking.bookingId)
        }
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
