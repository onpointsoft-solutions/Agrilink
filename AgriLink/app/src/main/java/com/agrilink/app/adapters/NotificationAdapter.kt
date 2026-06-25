package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemNotificationBinding
import com.agrilink.app.models.Notification
import com.agrilink.app.utils.toTimeAgo

/**
 * NotificationAdapter displays in-app notifications.
 * Unread notifications have a highlighted background.
 */
class NotificationAdapter(
    private val onItemClick: (Notification) -> Unit
) : ListAdapter<Notification, NotificationAdapter.NotificationViewHolder>(NotificationDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val binding = ItemNotificationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class NotificationViewHolder(private val binding: ItemNotificationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(notification: Notification) {
            binding.tvTitle.text = notification.title
            binding.tvMessage.text = notification.message
            binding.tvTime.text = notification.createdAt.toTimeAgo()

            // Highlight unread notifications with a subtle background
            binding.root.setBackgroundResource(
                if (!notification.isRead) R.color.notification_unread_bg
                else android.R.color.transparent
            )

            // Show unread indicator dot
            binding.viewUnreadDot.visibility =
                if (!notification.isRead) android.view.View.VISIBLE
                else android.view.View.GONE

            // Set icon based on notification type
            val iconRes = when (notification.type) {
                "booking_accepted" -> R.drawable.ic_check_circle
                "booking_rejected" -> R.drawable.ic_cancel
                "job_started" -> R.drawable.ic_agriculture
                "job_completed" -> R.drawable.ic_done_all
                else -> R.drawable.ic_notification
            }
            binding.ivIcon.setImageResource(iconRes)

            binding.root.setOnClickListener { onItemClick(notification) }
        }
    }

    class NotificationDiffCallback : DiffUtil.ItemCallback<Notification>() {
        override fun areItemsTheSame(oldItem: Notification, newItem: Notification) =
            oldItem.notificationId == newItem.notificationId
        override fun areContentsTheSame(oldItem: Notification, newItem: Notification) =
            oldItem == newItem
    }
}
