package com.agrilink.app.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.agrilink.app.databinding.ActivityRegisterBinding
import com.agrilink.app.models.User
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.AuthViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.Locale

/**
 * RegisterActivity handles new user registration.
 * Users select their role (Farmer or Owner) and fill in their details.
 */
class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val authViewModel: AuthViewModel by viewModels()
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var selectedRole = Constants.ROLE_FARMER

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        ) {
            detectLocation()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        setupCountyDropdown()
        setupRoleSelection()
        setupClickListeners()
        observeViewModel()
        checkLocationPermission()
    }

    private fun checkLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                detectLocation()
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

    private fun detectLocation() {
        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    val geocoder = Geocoder(this, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(it.latitude, it.longitude, 1)
                    if (!addresses.isNullOrEmpty()) {
                        val county = addresses[0].adminArea
                        if (county != null) {
                            val matchedCounty = Constants.COUNTIES.find { c ->
                                county.contains(c, ignoreCase = true)
                            }
                            if (matchedCounty != null) {
                                binding.actvCounty.setText(matchedCounty, false)
                            }
                        }
                    }
                }
            }
        } catch (e: SecurityException) {
            // Permission denied
        }
    }

    /**
     * Populates the county dropdown with all 47 Kenyan counties.
     */
    private fun setupCountyDropdown() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.COUNTIES)
        binding.actvCounty.setAdapter(adapter)
    }

    /**
     * Sets up role toggle buttons (Farmer / Owner).
     */
    private fun setupRoleSelection() {
        binding.btnFarmer.setOnClickListener {
            selectedRole = Constants.ROLE_FARMER
            binding.btnFarmer.isSelected = true
            binding.btnOwner.isSelected = false
        }

        binding.btnOwner.setOnClickListener {
            selectedRole = Constants.ROLE_OWNER
            binding.btnOwner.isSelected = true
            binding.btnFarmer.isSelected = false
        }

        // Default to Farmer
        binding.btnFarmer.isSelected = true
    }

    /**
     * Sets up click listeners for Register and Back buttons.
     */
    private fun setupClickListeners() {
        binding.btnRegister.setOnClickListener {
            if (validateInputs()) {
                registerUser()
            }
        }

        binding.countyLayout.setEndIconOnClickListener {
            checkLocationPermission()
        }

        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.tvLogin.setOnClickListener { finish() }
    }

    /**
     * Builds the User object and calls register on the ViewModel.
     */
    private fun registerUser() {
        val user = User(
            fullName = binding.etFullName.trimText(),
            email = binding.etEmail.trimText(),
            phone = binding.etPhone.trimText(),
            county = binding.actvCounty.trimText(),
            role = selectedRole
        )
        val password = binding.etPassword.trimText()
        authViewModel.register(user, password)
    }

    /**
     * Observes registration state from ViewModel.
     */
    private fun observeViewModel() {
        authViewModel.registerState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnRegister.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.btnRegister.isEnabled = true
                    // Navigate to login after successful registration
                    startActivity(
                        Intent(this, LoginActivity::class.java).apply {
                            putExtra("email_sent", true)
                            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                        }
                    )
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnRegister.isEnabled = true
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }

    /**
     * Validates all input fields and returns true if all pass.
     */
    private fun validateInputs(): Boolean {
        val nameValid = ValidationUtils.validateRequired(
            binding.fullNameLayout, binding.etFullName.trimText(), "Full name"
        )
        val emailValid = ValidationUtils.validateEmail(
            binding.emailLayout, binding.etEmail.trimText()
        )
        val phoneValid = ValidationUtils.validatePhone(
            binding.phoneLayout, binding.etPhone.trimText()
        )
        val countyValid = ValidationUtils.validateRequired(
            binding.countyLayout, binding.actvCounty.trimText(), "County"
        )
        val passwordValid = ValidationUtils.validatePassword(
            binding.passwordLayout, binding.etPassword.trimText()
        )
        val confirmValid = ValidationUtils.validatePasswordMatch(
            binding.confirmPasswordLayout,
            binding.etPassword.trimText(),
            binding.etConfirmPassword.trimText()
        )
        return nameValid && emailValid && phoneValid && countyValid && passwordValid && confirmValid
    }
}
