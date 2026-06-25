package com.agrilink.app.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.agrilink.app.R
import com.agrilink.app.databinding.ActivityOwnerMainBinding

/**
 * OwnerMainActivity is the main container for the tractor owner role.
 * Uses Navigation Component with a BottomNavigationView.
 * Fragments: Home, Tractors, Requests, Profile
 */
class OwnerMainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOwnerMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOwnerMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        navController.graph = navController.navInflater.inflate(R.navigation.owner_nav_graph)

        binding.bottomNav.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean =
        navController.navigateUp() || super.onSupportNavigateUp()
}
