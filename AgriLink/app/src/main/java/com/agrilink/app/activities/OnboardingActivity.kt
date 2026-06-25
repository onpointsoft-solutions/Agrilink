package com.agrilink.app.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.agrilink.app.R
import com.agrilink.app.adapters.OnboardingAdapter
import com.agrilink.app.databinding.ActivityOnboardingBinding
import com.agrilink.app.models.OnboardingItem
import com.agrilink.app.utils.PreferenceManager
import com.google.android.material.tabs.TabLayoutMediator

/**
 * OnboardingActivity shows a 3-page introduction to AgriLink.
 * Users can swipe through pages or skip directly to Login.
 */
class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var prefManager: PreferenceManager

    private val onboardingItems = listOf(
        OnboardingItem(
            title = "Welcome to AgriLink",
            description = "Connect farmers with tractor owners across Kenya. Digitizing agriculture, one booking at a time.",
            imageRes = R.drawable.onboarding_1
        ),
        OnboardingItem(
            title = "Find Tractors Nearby",
            description = "Browse available tractors in your county. Filter by type, price, and rating to find the perfect match.",
            imageRes = R.drawable.onboarding_2
        ),
        OnboardingItem(
            title = "Manage Bookings Easily",
            description = "Track your service requests in real-time. Get notified when your booking is accepted and when work begins.",
            imageRes = R.drawable.onboarding_3
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)

        setupViewPager()
        setupClickListeners()
    }

    /**
     * Sets up the ViewPager2 with onboarding pages and tab indicators.
     */
    private fun setupViewPager() {
        val adapter = OnboardingAdapter(onboardingItems)
        binding.viewPager.adapter = adapter

        // Connect TabLayout to ViewPager2 for dot indicators
        TabLayoutMediator(binding.tabIndicator, binding.viewPager) { _, _ -> }.attach()

        // Update button text based on page position
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateButtonState(position)
            }
        })
    }

    /**
     * Updates the Next/Get Started button based on current page.
     */
    private fun updateButtonState(position: Int) {
        if (position == onboardingItems.size - 1) {
            binding.btnNext.text = getString(R.string.get_started)
            binding.btnSkip.visibility = View.INVISIBLE
        } else {
            binding.btnNext.text = getString(R.string.next)
            binding.btnSkip.visibility = View.VISIBLE
        }
    }

    /**
     * Sets up click listeners for Next and Skip buttons.
     */
    private fun setupClickListeners() {
        binding.btnNext.setOnClickListener {
            val currentItem = binding.viewPager.currentItem
            if (currentItem < onboardingItems.size - 1) {
                binding.viewPager.currentItem = currentItem + 1
            } else {
                finishOnboarding()
            }
        }

        binding.btnSkip.setOnClickListener {
            finishOnboarding()
        }
    }

    /**
     * Marks onboarding as done and navigates to Login.
     */
    private fun finishOnboarding() {
        prefManager.isOnboardingDone = true
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
