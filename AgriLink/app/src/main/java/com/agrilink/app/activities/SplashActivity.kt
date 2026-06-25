package com.agrilink.app.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.agrilink.app.databinding.ActivitySplashBinding
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * SplashActivity is the entry point of AgriLink.
 * Displays the app logo and routes to: Onboarding, Login, or Dashboard.
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private lateinit var prefManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)

        // Wait 2 seconds then navigate to the appropriate screen
        lifecycleScope.launch {
            delay(2000)
            navigateToNext()
        }
    }

    /**
     * Determines the next screen based on onboarding status and login state.
     */
    private fun navigateToNext() {
        when {
            // Show onboarding if it hasn't been seen yet
            !prefManager.isOnboardingDone -> {
                startActivity(Intent(this, OnboardingActivity::class.java))
            }
            // If user is logged in, go to their dashboard
            prefManager.isLoggedIn() -> {
                navigateToDashboard(prefManager.userRole)
            }
            // Otherwise go to login
            else -> {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
        finish()
    }

    /**
     * Routes to the correct dashboard based on role.
     */
    private fun navigateToDashboard(role: String) {
        val intent = when (role) {
            Constants.ROLE_FARMER -> Intent(this, FarmerMainActivity::class.java)
            Constants.ROLE_OWNER -> Intent(this, OwnerMainActivity::class.java)
            Constants.ROLE_ADMIN -> Intent(this, AdminMainActivity::class.java)
            else -> Intent(this, LoginActivity::class.java)
        }
        startActivity(intent)
    }
}
