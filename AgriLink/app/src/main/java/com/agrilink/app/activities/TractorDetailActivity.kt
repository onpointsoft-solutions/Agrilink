package com.agrilink.app.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.R
import com.agrilink.app.adapters.ReviewAdapter
import com.agrilink.app.databinding.ActivityTractorDetailBinding
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.formatCurrency
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.ReviewViewModel
import com.agrilink.app.viewmodels.UserViewModel
import com.bumptech.glide.Glide

/**
 * TractorDetailActivity shows the full details of a tractor —
 * images, description, pricing, owner info, and reviews.
 * Farmers can book or favorite the tractor from here.
 */
class TractorDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTractorDetailBinding
    private val reviewViewModel: ReviewViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var reviewAdapter: ReviewAdapter
    private var tractor: Tractor? = null
    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTractorDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)
        tractor = intent.getParcelableExtra(Constants.EXTRA_TRACTOR)

        setupToolbar()
        setupReviewsRecyclerView()
        tractor?.let {
            populateTractorData(it)
            observeReviews(it.tractorId)
            checkFavoriteStatus(it.tractorId)
        }
        setupClickListeners()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    /**
     * Populates UI with tractor information.
     */
    private fun populateTractorData(tractor: Tractor) {
        // Load tractor image using Glide
        Glide.with(this)
            .load(tractor.imageUrl)
            .placeholder(R.drawable.placeholder_tractor)
            .error(R.drawable.placeholder_tractor)
            .into(binding.ivTractorImage)

        binding.tvTractorName.text = tractor.tractorName
        binding.tvTractorType.text = tractor.tractorType
        binding.tvCounty.text = tractor.county
        binding.tvDescription.text = tractor.description
        binding.tvPricePerAcre.text = tractor.pricePerAcre.formatCurrency() + " / acre"
        binding.tvPricePerHour.text = tractor.pricePerHour.formatCurrency() + " / hour"
        binding.tvHorsePower.text = "${tractor.horsePower} HP"
        binding.tvOwnerName.text = tractor.ownerName
        binding.ratingBar.rating = tractor.rating
        binding.tvRating.text = String.format("%.1f (${tractor.totalRatings} reviews)", tractor.rating)

        // Show availability chip
        if (tractor.availability) {
            binding.chipAvailability.text = "Available"
            binding.chipAvailability.setChipBackgroundColorResource(R.color.status_completed)
        } else {
            binding.chipAvailability.text = "Unavailable"
            binding.chipAvailability.setChipBackgroundColorResource(R.color.status_cancelled)
        }

        // Only farmers can book tractors
        if (prefManager.isFarmer() && tractor.availability) {
            binding.btnBook.show()
        } else {
            binding.btnBook.hide()
        }
    }

    private fun setupReviewsRecyclerView() {
        reviewAdapter = ReviewAdapter()
        binding.rvReviews.apply {
            adapter = reviewAdapter
            layoutManager = LinearLayoutManager(this@TractorDetailActivity)
        }
    }

    private fun observeReviews(tractorId: String) {
        reviewViewModel.getTractorReviews(tractorId).observe(this) { resource ->
            when (resource) {
                is Resource.Success -> {
                    val reviews = resource.data
                    if (reviews.isEmpty()) {
                        binding.tvNoReviews.show()
                        binding.rvReviews.hide()
                    } else {
                        binding.tvNoReviews.hide()
                        binding.rvReviews.show()
                        reviewAdapter.submitList(reviews)
                    }
                }
                else -> {}
            }
        }
    }

    /**
     * Checks if this tractor is in the user's favorites.
     */
    private fun checkFavoriteStatus(tractorId: String) {
        if (!prefManager.isFarmer()) return
        userViewModel.loadFavorites(prefManager.userId)
        userViewModel.favorites.observe(this) { resource ->
            if (resource is Resource.Success) {
                isFavorite = resource.data.contains(tractorId)
                updateFavoriteIcon()
            }
        }
    }

    private fun updateFavoriteIcon() {
        binding.fabFavorite.setImageResource(
            if (isFavorite) R.drawable.ic_favorite_filled
            else R.drawable.ic_favorite_outline
        )
    }

    private fun setupClickListeners() {
        // Book This Tractor button
        binding.btnBook.setOnClickListener {
            tractor?.let {
                val intent = Intent(this, BookingActivity::class.java).apply {
                    putExtra(Constants.EXTRA_TRACTOR, it)
                }
                startActivity(intent)
            }
        }

        // Favorite toggle
        binding.fabFavorite.setOnClickListener {
            tractor?.let {
                isFavorite = !isFavorite
                updateFavoriteIcon()
                userViewModel.toggleFavorite(prefManager.userId, it.tractorId, isFavorite)
            }
        }

        // View on Map button
        binding.btnViewMap.setOnClickListener {
            tractor?.let {
                val intent = Intent(this, MapActivity::class.java).apply {
                    putExtra("latitude", it.latitude)
                    putExtra("longitude", it.longitude)
                    putExtra("title", it.tractorName)
                }
                startActivity(intent)
            }
        }

        // Chat with owner
        binding.btnChat.setOnClickListener {
            tractor?.let {
                val intent = Intent(this, ChatActivity::class.java).apply {
                    putExtra(Constants.EXTRA_OWNER_ID, it.ownerId)
                    putExtra("owner_name", it.ownerName)
                    putExtra("booking_id", "pre_${it.tractorId}")
                }
                startActivity(intent)
            }
        }
    }
}
