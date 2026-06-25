package com.agrilink.app.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.agrilink.app.databinding.ActivityProfileBinding
import com.agrilink.app.models.User
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.UserViewModel
import com.bumptech.glide.Glide

/**
 * ProfileActivity lets all users view and edit their profile information.
 * Supports profile image upload to Firebase Storage.
 */
class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val userViewModel: UserViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager
    private var currentUser: User? = null

    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val imageUri: Uri? = result.data?.data
            imageUri?.let { uri ->
                Glide.with(this).load(uri).circleCrop().into(binding.ivProfileImage)
                userViewModel.uploadProfileImage(prefManager.userId, uri)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)

        setupToolbar()
        setupDropdown()
        loadUserProfile()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupDropdown() {
        val countyAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, Constants.COUNTIES)
        binding.actvCounty.setAdapter(countyAdapter)
    }

    private fun loadUserProfile() {
        userViewModel.loadUser(prefManager.userId)
    }

    private fun observeViewModel() {
        userViewModel.userDetail.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    currentUser = resource.data
                    populateFields(resource.data)
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.root.showSnackbar(resource.message)
                }
            }
        }

        userViewModel.updateProfileState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.root.showSnackbar("Profile updated successfully")
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.root.showSnackbar(resource.message)
                }
            }
        }

        userViewModel.uploadImageState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.root.showSnackbar("Profile image updated")
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }

    private fun populateFields(user: User) {
        binding.etFullName.setText(user.fullName)
        binding.etEmail.setText(user.email)
        binding.etPhone.setText(user.phone)
        binding.actvCounty.setText(user.county, false)
        binding.tvRole.text = user.role.replaceFirstChar { it.uppercase() }

        if (user.profileImage.isNotEmpty()) {
            Glide.with(this)
                .load(user.profileImage)
                .circleCrop()
                .into(binding.ivProfileImage)
        }
    }

    private fun setupClickListeners() {
        binding.ivProfileImage.setOnClickListener { openImagePicker() }
        binding.btnEditImage.setOnClickListener { openImagePicker() }

        binding.btnSaveProfile.setOnClickListener {
            if (validateInputs()) saveProfile()
        }

        binding.btnLogout.setOnClickListener {
            showLogoutDialog()
        }
    }

    private fun openImagePicker() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        imagePickerLauncher.launch(intent)
    }

    private fun saveProfile() {
        val user = currentUser?.copy(
            fullName = binding.etFullName.trimText(),
            phone = binding.etPhone.trimText(),
            county = binding.actvCounty.trimText()
        ) ?: return
        userViewModel.updateProfile(user)
    }

    private fun showLogoutDialog() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                prefManager.clearSession()
                startActivity(
                    Intent(this, LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun validateInputs(): Boolean {
        val nameValid = ValidationUtils.validateRequired(binding.fullNameLayout, binding.etFullName.trimText(), "Full name")
        val phoneValid = ValidationUtils.validatePhone(binding.phoneLayout, binding.etPhone.trimText())
        val countyValid = ValidationUtils.validateRequired(binding.countyLayout, binding.actvCounty.trimText(), "County")
        return nameValid && phoneValid && countyValid
    }
}
