package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemAdminUserBinding
import com.agrilink.app.models.User
import com.agrilink.app.utils.toFormattedDate
import com.bumptech.glide.Glide

/**
 * AdminUserAdapter displays users for the admin management screen.
 * Shows name, role, status and provides a suspend/unsuspend action.
 */
class AdminUserAdapter(
    private val onSuspendClick: (User) -> Unit
) : ListAdapter<User, AdminUserAdapter.UserViewHolder>(UserDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemAdminUserBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class UserViewHolder(private val binding: ItemAdminUserBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User) {
            binding.tvFullName.text = user.fullName
            binding.tvEmail.text = user.email
            binding.tvPhone.text = user.phone
            binding.tvRole.text = user.role.replaceFirstChar { it.uppercase() }
            binding.tvCounty.text = user.county
            binding.tvJoinDate.text = "Joined: ${user.createdAt.toFormattedDate()}"

            // Show suspension status
            if (user.isSuspended) {
                binding.chipStatus.text = "Suspended"
                binding.chipStatus.setChipBackgroundColorResource(R.color.status_cancelled)
                binding.btnSuspend.text = "Unsuspend"
            } else {
                binding.chipStatus.text = "Active"
                binding.chipStatus.setChipBackgroundColorResource(R.color.status_completed)
                binding.btnSuspend.text = "Suspend"
            }

            // Load profile image
            if (user.profileImage.isNotEmpty()) {
                Glide.with(binding.root.context)
                    .load(user.profileImage)
                    .circleCrop()
                    .placeholder(R.drawable.ic_person)
                    .into(binding.ivProfileImage)
            } else {
                binding.ivProfileImage.setImageResource(R.drawable.ic_person)
            }

            binding.btnSuspend.setOnClickListener { onSuspendClick(user) }
        }
    }

    class UserDiffCallback : DiffUtil.ItemCallback<User>() {
        override fun areItemsTheSame(oldItem: User, newItem: User) = oldItem.uid == newItem.uid
        override fun areContentsTheSame(oldItem: User, newItem: User) = oldItem == newItem
    }
}
