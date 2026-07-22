package com.agrilink.app.activities

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.agrilink.app.R
import com.agrilink.app.databinding.ActivityAddEditTractorBinding
import com.agrilink.app.models.Tractor
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.TractorViewModel
import com.agrilink.app.viewmodels.UserViewModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.bumptech.glide.Glide
import java.util.Locale

/**
 * AddEditTractorActivity allows owners to add new tractors or edit existing ones.
 * Supports image selection from gallery and uploads to Firebase Storage.
 */
class AddEditTractorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditTractorBinding
    private val tractorViewModel: TractorViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private var editingTractor: Tractor? = null
    private var selectedImageUri: Uri? = null
    private var ownerName = ""

    // Location permission launcher
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        if (permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        ) {
            detectLocation()
        }
    }

    // Image picker launcher
    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            selectedImageUri = result.data?.data
            Glide.with(this).load(selectedImageUri).into(binding.ivTractorImage)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditTractorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        editingTractor = intent.getParcelableExtra(Constants.EXTRA_TRACTOR)

        setupToolbar()
        setupDropdowns()
        loadOwnerName()
        editingTractor?.let { populateFields(it) } ?: run {
            checkLocationPermission()
        }
        setupClickListeners()
        observeViewModel()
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

    private fun setupToolbar() {
        binding.toolbar.title = if (editingTractor != null) "Edit Tractor" else "Add Tractor"
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupDropdowns() {
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.TRACTOR_TYPES)
        binding.actvTractorType.setAdapter(typeAdapter)

        val countyAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.COUNTIES)
        binding.actvCounty.setAdapter(countyAdapter)
    }

    /**
     * Loads the owner's name for embedding in the tractor record.
     */
    private fun loadOwnerName() {
        userViewModel.loadUser(prefManager.userId)
        userViewModel.userDetail.observe(this) { resource ->
            if (resource is Resource.Success) ownerName = resource.data.fullName
        }
    }

    /**
     * Pre-fills fields when editing an existing tractor.
     */
    private fun populateFields(tractor: Tractor) {
        binding.etTractorName.setText(tractor.tractorName)
        binding.etRegistrationNumber.setText(tractor.registrationNumber)
        binding.actvTractorType.setText(tractor.tractorType, false)
        binding.etHorsePower.setText(tractor.horsePower.toString())
        binding.etPricePerAcre.setText(tractor.pricePerAcre.toString())
        binding.etPricePerHour.setText(tractor.pricePerHour.toString())
        binding.actvCounty.setText(tractor.county, false)
        binding.etDescription.setText(tractor.description)
        binding.switchAvailability.isChecked = tractor.availability

        if (tractor.imageUrl.isNotEmpty()) {
            Glide.with(this).load(tractor.imageUrl)
                .placeholder(R.drawable.placeholder_tractor)
                .into(binding.ivTractorImage)
        }
    }

    private fun setupClickListeners() {
        binding.ivTractorImage.setOnClickListener { openImagePicker() }
        binding.btnSelectImage.setOnClickListener { openImagePicker() }

        binding.countyLayout.setEndIconOnClickListener {
            checkLocationPermission()
        }

        binding.btnSaveTractor.setOnClickListener {
            if (validateInputs()) saveTractor()
        }
    }

    private fun openImagePicker() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        imagePickerLauncher.launch(intent)
    }

    /**
     * Builds the Tractor object and calls the appropriate save method.
     */
    private fun saveTractor() {
        val tractor = Tractor(
            tractorId = editingTractor?.tractorId ?: "",
            ownerId = prefManager.userId,
            ownerName = ownerName,
            tractorName = binding.etTractorName.trimText(),
            registrationNumber = binding.etRegistrationNumber.trimText(),
            tractorType = binding.actvTractorType.trimText(),
            horsePower = binding.etHorsePower.trimText().toIntOrNull() ?: 0,
            pricePerAcre = binding.etPricePerAcre.trimText().toDoubleOrNull() ?: 0.0,
            pricePerHour = binding.etPricePerHour.trimText().toDoubleOrNull() ?: 0.0,
            county = binding.actvCounty.trimText(),
            description = binding.etDescription.trimText(),
            availability = binding.switchAvailability.isChecked,
            imageUrl = editingTractor?.imageUrl ?: "",
            rating = editingTractor?.rating ?: 0f,
            totalRatings = editingTractor?.totalRatings ?: 0
        )

        if (editingTractor != null) {
            tractorViewModel.updateTractor(tractor, selectedImageUri)
        } else {
            tractorViewModel.addTractor(tractor, selectedImageUri)
        }
    }

    private fun observeViewModel() {
        tractorViewModel.saveTractorState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnSaveTractor.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnSaveTractor.isEnabled = true
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }

    private fun validateInputs(): Boolean {
        val nameValid = ValidationUtils.validateRequired(binding.tractorNameLayout, binding.etTractorName.trimText(), "Tractor name")
        val regValid = ValidationUtils.validateRequired(binding.regNumberLayout, binding.etRegistrationNumber.trimText(), "Registration number")
        val typeValid = ValidationUtils.validateRequired(binding.tractorTypeLayout, binding.actvTractorType.trimText(), "Tractor type")
        val hpValid = ValidationUtils.validatePositiveNumber(binding.horsePowerLayout, binding.etHorsePower.trimText(), "Horsepower")
        val priceAcreValid = ValidationUtils.validatePositiveNumber(binding.pricePerAcreLayout, binding.etPricePerAcre.trimText(), "Price per acre")
        val countyValid = ValidationUtils.validateRequired(binding.countyLayout, binding.actvCounty.trimText(), "County")
        return nameValid && regValid && typeValid && hpValid && priceAcreValid && countyValid
    }
}
