package com.agrilink.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrilink.app.R
import com.agrilink.app.databinding.ItemOwnerTractorBinding
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.formatCurrency
import com.bumptech.glide.Glide

/**
 * OwnerTractorAdapter displays tractors in the owner's fleet management screen.
 * Provides edit, delete, and availability toggle actions per item.
 */
class OwnerTractorAdapter(
    private val onEditClick: (Tractor) -> Unit,
    private val onDeleteClick: (Tractor) -> Unit,
    private val onAvailabilityChange: (Tractor, Boolean) -> Unit
) : ListAdapter<Tractor, OwnerTractorAdapter.OwnerTractorViewHolder>(TractorDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OwnerTractorViewHolder {
        val binding = ItemOwnerTractorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OwnerTractorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OwnerTractorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class OwnerTractorViewHolder(private val binding: ItemOwnerTractorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tractor: Tractor) {
            Glide.with(binding.root.context)
                .load(tractor.imageUrl)
                .placeholder(R.drawable.placeholder_tractor)
                .centerCrop()
                .into(binding.ivTractorImage)

            binding.tvTractorName.text = tractor.tractorName
            binding.tvTractorType.text = tractor.tractorType
            binding.tvRegistration.text = "Reg: ${tractor.registrationNumber}"
            binding.tvPrice.text = "${tractor.pricePerAcre.formatCurrency()}/acre"
            binding.tvHorsePower.text = "${tractor.horsePower} HP"
            binding.ratingBar.rating = tractor.rating
            binding.tvJobs.text = "${tractor.totalJobs} jobs completed"

            // Availability switch — disable listener first to avoid firing on bind
            binding.switchAvailability.setOnCheckedChangeListener(null)
            binding.switchAvailability.isChecked = tractor.availability
            binding.switchAvailability.setOnCheckedChangeListener { _, isChecked ->
                onAvailabilityChange(tractor, isChecked)
            }

            binding.btnEdit.setOnClickListener { onEditClick(tractor) }
            binding.btnDelete.setOnClickListener { onDeleteClick(tractor) }
        }
    }

    class TractorDiffCallback : DiffUtil.ItemCallback<Tractor>() {
        override fun areItemsTheSame(oldItem: Tractor, newItem: Tractor) =
            oldItem.tractorId == newItem.tractorId
        override fun areContentsTheSame(oldItem: Tractor, newItem: Tractor) =
            oldItem == newItem
    }
}
