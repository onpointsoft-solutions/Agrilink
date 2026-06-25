package com.agrilink.app.fragments.owner

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.adapters.BookingAdapter
import com.agrilink.app.databinding.FragmentOwnerRequestsBinding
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

/**
 * OwnerRequestsFragment shows all booking requests for a tractor owner,
 * filtered by status tabs. Owners can accept, reject, start, and complete jobs.
 */
class OwnerRequestsFragment : Fragment() {

    private var _binding: FragmentOwnerRequestsBinding? = null
    private val binding get() = _binding!!

    private val bookingViewModel: BookingViewModel by viewModels()
    private val notificationViewModel: NotificationViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var bookingAdapter: BookingAdapter
    private var allBookings = listOf<Booking>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOwnerRequestsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        setupRecyclerView()
        setupTabFilters()
        observeBookings()
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter(
            isFarmerView = false,
            onAcceptClick = { booking -> handleAccept(booking) },
            onRejectClick = { booking -> handleReject(booking) },
            onStartClick = { booking -> handleStart(booking) },
            onCompleteClick = { booking -> handleComplete(booking) },
            onChatClick = { booking -> openChat(booking) }
        )
        binding.rvRequests.apply {
            adapter = bookingAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupTabFilters() {
        binding.chipAll.setOnClickListener { filterBookings("all") }
        binding.chipPending.setOnClickListener { filterBookings(BookingStatus.PENDING) }
        binding.chipActive.setOnClickListener { filterBookings("active") }
        binding.chipCompleted.setOnClickListener { filterBookings(BookingStatus.COMPLETED) }
    }

    private fun filterBookings(filter: String) {
        val filtered = when (filter) {
            BookingStatus.PENDING -> allBookings.filter { it.status == BookingStatus.PENDING }
            "active" -> allBookings.filter {
                it.status in listOf(BookingStatus.ACCEPTED, BookingStatus.ASSIGNED, BookingStatus.IN_PROGRESS)
            }
            BookingStatus.COMPLETED -> allBookings.filter {
                it.status in listOf(BookingStatus.COMPLETED, BookingStatus.RATED)
            }
            else -> allBookings
        }
        bookingAdapter.submitList(filtered)
        if (filtered.isEmpty()) { binding.tvEmpty.show(); binding.rvRequests.hide() }
        else { binding.tvEmpty.hide(); binding.rvRequests.show() }
    }

    private fun observeBookings() {
        bookingViewModel.getOwnerBookings(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    allBookings = resource.data
                    bookingAdapter.submitList(allBookings)
                    if (allBookings.isEmpty()) { binding.tvEmpty.show(); binding.rvRequests.hide() }
                    else { binding.tvEmpty.hide(); binding.rvRequests.show() }
                }
                is Resource.Error -> binding.progressBar.hide()
            }
        }
    }

    private fun handleAccept(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.ACCEPTED)
        notificationViewModel.sendNotification(Notification(
            userId = booking.farmerId,
            title = "Booking Accepted! 🎉",
            message = "Your booking for ${booking.tractorName} has been accepted.",
            type = NotificationType.BOOKING_ACCEPTED,
            bookingId = booking.bookingId
        ))
    }

    private fun handleReject(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.REJECTED)
        notificationViewModel.sendNotification(Notification(
            userId = booking.farmerId,
            title = "Booking Update",
            message = "Your booking for ${booking.tractorName} could not be fulfilled.",
            type = NotificationType.BOOKING_REJECTED,
            bookingId = booking.bookingId
        ))
    }

    private fun handleStart(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.IN_PROGRESS)
        notificationViewModel.sendNotification(Notification(
            userId = booking.farmerId,
            title = "Work Started!",
            message = "${booking.ownerName} has started working on your farm.",
            type = NotificationType.JOB_STARTED,
            bookingId = booking.bookingId
        ))
    }

    private fun handleComplete(booking: Booking) {
        bookingViewModel.updateBookingStatus(booking.bookingId, BookingStatus.COMPLETED)
        notificationViewModel.sendNotification(Notification(
            userId = booking.farmerId,
            title = "Job Completed ✅",
            message = "Work has been completed. Please rate the service.",
            type = NotificationType.JOB_COMPLETED,
            bookingId = booking.bookingId
        ))
    }

    private fun openChat(booking: Booking) {
        val intent = android.content.Intent(requireContext(), com.agrilink.app.activities.ChatActivity::class.java).apply {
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
