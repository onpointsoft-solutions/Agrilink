package com.agrilink.app.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.agrilink.app.R
import com.agrilink.app.databinding.ActivityFarmerMainBinding

/**
 * FarmerMainActivity is the main container for the farmer role.
 * Uses Navigation Component with a BottomNavigationView.
 * Fragments: Home, Requests, Notifications, Profile
 */
class FarmerMainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFarmerMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFarmerMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    /**
     * Wires up the NavHostFragment with the BottomNavigationView.
     */
    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Inflate farmer navigation graph
        navController.graph = navController.navInflater.inflate(R.navigation.farmer_nav_graph)

        // Connect bottom nav to navigation controller
        binding.bottomNav.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp() || super.onSupportNavigateUp()
}
