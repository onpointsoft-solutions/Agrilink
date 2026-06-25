package com.agrilink.app.fragments.shared

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.agrilink.app.activities.LoginActivity
import com.agrilink.app.activities.ProfileActivity
import com.agrilink.app.databinding.FragmentProfileBinding
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.toFormattedDate
import com.agrilink.app.viewmodels.AuthViewModel
import com.agrilink.app.viewmodels.UserViewModel
import com.bumptech.glide.Glide

/**
 * ProfileFragment shows the user's profile summary in the main navigation.
 * Provides quick access to Edit Profile and Logout.
 */
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val userViewModel: UserViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefManager = PreferenceManager(requireContext())

        loadUserProfile()
        setupClickListeners()
    }

    override fun onResume() {
        super.onResume()
        // Reload profile when returning from ProfileActivity
        loadUserProfile()
    }

    private fun loadUserProfile() {
        userViewModel.loadUser(prefManager.userId)
        userViewModel.userDetail.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> binding.progressBar.show()
                is Resource.Success -> {
                    binding.progressBar.hide()
                    val user = resource.data
                    binding.tvFullName.text = user.fullName
                    binding.tvEmail.text = user.email
                    binding.tvPhone.text = user.phone
                    binding.tvCounty.text = user.county
                    binding.tvRole.text = user.role.replaceFirstChar { it.uppercase() }
                    binding.tvMemberSince.text = "Member since ${user.createdAt.toFormattedDate()}"

                    if (user.profileImage.isNotEmpty()) {
                        Glide.with(this)
                            .load(user.profileImage)
                            .circleCrop()
                            .into(binding.ivProfileImage)
                    }
                }
                is Resource.Error -> binding.progressBar.hide()
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnEditProfile.setOnClickListener {
            startActivity(Intent(requireContext(), ProfileActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                authViewModel.logout()
                prefManager.clearSession()
                startActivity(
                    Intent(requireContext(), LoginActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
