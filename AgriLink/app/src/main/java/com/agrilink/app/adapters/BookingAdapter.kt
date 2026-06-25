package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemBookingBinding
import com.agrilink.app.models.Booking
import com.agrilink.app.models.BookingStatus
import com.agrilink.app.utils.formatCurrency
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.toFormattedDateTime

/**
 * BookingAdapter is shared between farmer and owner views.
 * Shows different action buttons depending on the role (isFarmerView).
 *
 * Status color coding:
 *   Pending     → Yellow
 *   Accepted    → Blue
 *   In Progress → Orange
 *   Completed   → Green
 *   Cancelled   → Red
 */
class BookingAdapter(
    private val isFarmerView: Boolean,
    private val onCancelClick: ((Booking) -> Unit)? = null,
    private val onRateClick: ((Booking) -> Unit)? = null,
    private val onAcceptClick: ((Booking) -> Unit)? = null,
    private val onRejectClick: ((Booking) -> Unit)? = null,
    private val onStartClick: ((Booking) -> Unit)? = null,
    private val onCompleteClick: ((Booking) -> Unit)? = null,
    private val onChatClick: ((Booking) -> Unit)? = null
) : ListAdapter<Booking, BookingAdapter.BookingViewHolder>(BookingDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BookingViewHolder(private val binding: ItemBookingBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(booking: Booking) {
            binding.tvServiceType.text = booking.serviceType
            binding.tvFarmSize.text = "${booking.farmSize} acres"
            binding.tvCounty.text = "${booking.county}, ${booking.village}"
            binding.tvPreferredDate.text = booking.preferredDate
            binding.tvAmount.text = booking.totalAmount.formatCurrency()
            binding.tvCreatedAt.text = booking.createdAt.toFormattedDateTime()

            // Show farmer or tractor name based on view type
            if (isFarmerView) {
                binding.tvPrimaryLabel.text = "Tractor: ${booking.tractorName}"
                binding.tvSecondaryLabel.text = "Owner: ${booking.ownerName}"
            } else {
                binding.tvPrimaryLabel.text = "Farmer: ${booking.farmerName}"
                binding.tvSecondaryLabel.text = "Phone: ${booking.farmerPhone}"
            }

            // Set status chip text and color
            binding.chipStatus.text = booking.status.replace("_", " ").replaceFirstChar { it.uppercase() }
            val colorRes = when (booking.status) {
                BookingStatus.PENDING -> R.color.status_pending
                BookingStatus.ACCEPTED, BookingStatus.ASSIGNED -> R.color.status_accepted
                BookingStatus.IN_PROGRESS -> R.color.status_in_progress
                BookingStatus.COMPLETED, BookingStatus.RATED -> R.color.status_completed
                else -> R.color.status_cancelled
            }
            binding.chipStatus.setChipBackgroundColorResource(colorRes)

            setupActionButtons(booking)
        }

        /**
         * Shows/hides action buttons based on role and booking status.
         */
        private fun setupActionButtons(booking: Booking) {
            // Hide all buttons first
            binding.btnCancel.hide()
            binding.btnRate.hide()
            binding.btnAccept.hide()
            binding.btnReject.hide()
            binding.btnStart.hide()
            binding.btnComplete.hide()
            binding.btnChat.show()  // Chat always visible

            if (isFarmerView) {
                // Farmer: cancel if pending, rate if completed and not yet rated
                if (booking.status == BookingStatus.PENDING) binding.btnCancel.show()
                if (booking.status == BookingStatus.COMPLETED && !booking.isRated) binding.btnRate.show()
            } else {
                // Owner: accept/reject if pending, start if accepted, complete if in progress
                when (booking.status) {
                    BookingStatus.PENDING -> {
                        binding.btnAccept.show()
                        binding.btnReject.show()
                    }
                    BookingStatus.ACCEPTED, BookingStatus.ASSIGNED -> binding.btnStart.show()
                    BookingStatus.IN_PROGRESS -> binding.btnComplete.show()
                }
            }

            binding.btnCancel.setOnClickListener { onCancelClick?.invoke(booking) }
            binding.btnRate.setOnClickListener { onRateClick?.invoke(booking) }
            binding.btnAccept.setOnClickListener { onAcceptClick?.invoke(booking) }
            binding.btnReject.setOnClickListener { onRejectClick?.invoke(booking) }
            binding.btnStart.setOnClickListener { onStartClick?.invoke(booking) }
            binding.btnComplete.setOnClickListener { onCompleteClick?.invoke(booking) }
            binding.btnChat.setOnClickListener { onChatClick?.invoke(booking) }
        }
    }

    class BookingDiffCallback : DiffUtil.ItemCallback<Booking>() {
        override fun areItemsTheSame(oldItem: Booking, newItem: Booking) =
            oldItem.bookingId == newItem.bookingId
        override fun areContentsTheSame(oldItem: Booking, newItem: Booking) =
            oldItem == newItem
    }
}
