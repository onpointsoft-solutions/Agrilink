package com.agrilink.app.fragments.farmer

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrilink.app.R
import com.agrilink.app.activities.TractorDetailActivity
import com.agrilink.app.adapters.TractorAdapter
import com.agrilink.app.databinding.FragmentFarmerHomeBinding
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.viewmodels.BookingViewModel
import com.agrilink.app.viewmodels.TractorViewModel
import com.agrilink.app.viewmodels.UserViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.Locale

/**
 * FarmerHomeFragment is the main dashboard for farmers.
 * Shows summary stats, search filters, and the list of available tractors.
 */
class FarmerHomeFragment : Fragment() {

    private var _binding: FragmentFarmerHomeBinding? = null
    private val binding get() = _binding!!

    private val tractorViewModel: TractorViewModel by viewModels()
    private val bookingViewModel: BookingViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var tractorAdapter: TractorAdapter
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        ) {
            getCurrentLocation()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFarmerHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        loadUserName()
        setupSearchFilters()
        setupTractorList()
        loadDashboardStats()
        observeViewModel()
        checkLocationPermission()
    }

    private fun checkLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                getCurrentLocation()
            }
            else -> {
                requestPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }
        }
    }

    private fun getCurrentLocation() {
        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    val geocoder = Geocoder(requireContext(), Locale.getDefault())
                    val addresses = geocoder.getFromLocation(it.latitude, it.longitude, 1)
                    if (!addresses.isNullOrEmpty()) {
                        val county = addresses[0].adminArea // This often contains the County in Kenya
                        if (county != null) {
                            // Find matching county in our list
                            val matchedCounty = Constants.COUNTIES.find { c ->
                                county.contains(c, ignoreCase = true)
                            }
                            if (matchedCounty != null) {
                                binding.actvCountyFilter.setText(matchedCounty, false)
                                tractorViewModel.searchTractors(county = matchedCounty)
                            }
                        }
                    }
                }
            }
        } catch (e: SecurityException) {
            // Permission not granted
        }
    }

    /**
     * Loads the farmer's name for the welcome card.
     */
    private fun loadUserName() {
        userViewModel.loadUser(prefManager.userId)
        userViewModel.userDetail.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) {
                binding.tvWelcome.text = "Hello, ${resource.data.fullName.split(" ").first()} 👋"
            }
        }
    }

    /**
     * Sets up county and tractor type filter dropdowns.
     */
    private fun setupSearchFilters() {
        val countyAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, Constants.COUNTIES)
        binding.actvCountyFilter.setAdapter(countyAdapter)

        val typeAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, Constants.TRACTOR_TYPES)
        binding.actvTypeFilter.setAdapter(typeAdapter)

        binding.btnSearch.setOnClickListener {
            val county = binding.actvCountyFilter.text.toString()
            val type = binding.actvTypeFilter.text.toString()
            tractorViewModel.searchTractors(county = county, tractorType = type)
        }

        binding.btnClearFilters.setOnClickListener {
            binding.actvCountyFilter.setText("")
            binding.actvTypeFilter.setText("")
            tractorViewModel.searchTractors()
        }
    }

    private fun setupTractorList() {
        tractorAdapter = TractorAdapter { tractor ->
            // Navigate to tractor detail on click
            val intent = Intent(requireContext(), TractorDetailActivity::class.java).apply {
                putExtra(Constants.EXTRA_TRACTOR, tractor)
            }
            startActivity(intent)
        }
        binding.rvTractors.apply {
            adapter = tractorAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        // SwipeRefresh support
        binding.swipeRefresh.setOnRefreshListener {
            observeViewModel()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun loadDashboardStats() {
        bookingViewModel.getFarmerBookings(prefManager.userId).observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) {
                val bookings = resource.data
                binding.tvActiveCount.text = bookings.count {
                    it.status in listOf("pending", "accepted", "in_progress")
                }.toString()
                binding.tvCompletedCount.text = bookings.count {
                    it.status == "completed" || it.status == "rated"
                }.toString()
            }
        }
    }

    private fun observeViewModel() {
        tractorViewModel.getAllAvailableTractors().observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val tractors = resource.data
                    if (tractors.isEmpty()) {
                        binding.tvEmpty.show()
                        binding.rvTractors.hide()
                    } else {
                        binding.tvEmpty.hide()
                        binding.rvTractors.show()
                        tractorAdapter.submitList(tractors)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                }
            }
        }

        tractorViewModel.searchResults.observe(viewLifecycleOwner) { resource ->
            if (resource is Resource.Success) {
                tractorAdapter.submitList(resource.data)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
