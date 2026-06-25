package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemReviewBinding
import com.agrilink.app.models.Review
import com.agrilink.app.utils.toFormattedDate
import com.bumptech.glide.Glide

/**
 * ReviewAdapter displays reviews for a tractor in the detail screen.
 */
class ReviewAdapter : ListAdapter<Review, ReviewAdapter.ReviewViewHolder>(ReviewDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val binding = ItemReviewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ReviewViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ReviewViewHolder(private val binding: ItemReviewBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(review: Review) {
            binding.tvFarmerName.text = review.farmerName
            binding.tvComment.text = review.comment.ifEmpty { "No comment provided." }
            binding.ratingBar.rating = review.rating
            binding.tvRating.text = String.format("%.1f", review.rating)
            binding.tvDate.text = review.createdAt.toFormattedDate()

            // Load farmer's profile image if available
            if (review.farmerImage.isNotEmpty()) {
                Glide.with(binding.root.context)
                    .load(review.farmerImage)
                    .circleCrop()
                    .placeholder(R.drawable.ic_person)
                    .into(binding.ivFarmerImage)
            } else {
                binding.ivFarmerImage.setImageResource(R.drawable.ic_person)
            }
        }
    }

    class ReviewDiffCallback : DiffUtil.ItemCallback<Review>() {
        override fun areItemsTheSame(oldItem: Review, newItem: Review) =
            oldItem.reviewId == newItem.reviewId
        override fun areContentsTheSame(oldItem: Review, newItem: Review) =
            oldItem == newItem
    }
}
