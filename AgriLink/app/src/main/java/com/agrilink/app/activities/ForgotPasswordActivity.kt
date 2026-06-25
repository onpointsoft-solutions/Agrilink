package com.agrilink.app.activities

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.agrilink.app.databinding.ActivityForgotPasswordBinding
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.AuthViewModel

/**
 * ForgotPasswordActivity lets the user request a password reset email.
 */
class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
        observeViewModel()
    }

    private fun setupClickListeners() {
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnSendReset.setOnClickListener {
            val email = binding.etEmail.trimText()
            if (ValidationUtils.validateEmail(binding.emailLayout, email)) {
                authViewModel.resetPassword(email)
            }
        }
    }

    private fun observeViewModel() {
        authViewModel.resetState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnSendReset.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.btnSendReset.isEnabled = true
                    binding.root.showSnackbar("Reset link sent! Check your email.")
                    // Show success state
                    binding.layoutForm.hide()
                    binding.layoutSuccess.show()
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnSendReset.isEnabled = true
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }
}
