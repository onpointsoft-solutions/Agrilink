package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemTractorBinding
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.formatCurrency
import com.bumptech.glide.Glide

/**
 * TractorAdapter displays a list of available tractors for farmers.
 * Uses DiffUtil for efficient list updates.
 */
class TractorAdapter(
    private val onItemClick: (Tractor) -> Unit
) : ListAdapter<Tractor, TractorAdapter.TractorViewHolder>(TractorDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TractorViewHolder {
        val binding = ItemTractorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TractorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TractorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TractorViewHolder(private val binding: ItemTractorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tractor: Tractor) {
            // Load tractor image using Glide with placeholder
            Glide.with(binding.root.context)
                .load(tractor.imageUrl)
                .placeholder(R.drawable.placeholder_tractor)
                .error(R.drawable.placeholder_tractor)
                .centerCrop()
                .into(binding.ivTractorImage)

            binding.tvTractorName.text = tractor.tractorName
            binding.tvTractorType.text = tractor.tractorType
            binding.tvCounty.text = tractor.county
            binding.tvPricePerAcre.text = "${tractor.pricePerAcre.formatCurrency()}/acre"
            binding.ratingBar.rating = tractor.rating
            binding.tvRating.text = String.format("%.1f", tractor.rating)
            binding.tvOwnerName.text = "By ${tractor.ownerName}"

            // Show availability chip with color
            binding.chipAvailability.apply {
                text = if (tractor.availability) "Available" else "Unavailable"
                setChipBackgroundColorResource(
                    if (tractor.availability) R.color.status_completed
                    else R.color.status_cancelled
                )
            }

            binding.root.setOnClickListener { onItemClick(tractor) }
        }
    }

    class TractorDiffCallback : DiffUtil.ItemCallback<Tractor>() {
        override fun areItemsTheSame(oldItem: Tractor, newItem: Tractor) =
            oldItem.tractorId == newItem.tractorId
        override fun areContentsTheSame(oldItem: Tractor, newItem: Tractor) =
            oldItem == newItem
    }
}
