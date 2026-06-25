package com.agrilink.app.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.agrilink.app.R
import com.agrilink.app.databinding.ActivityLoginBinding
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.PreferenceManager
import com.agrilink.app.utils.Resource
import com.agrilink.app.utils.ValidationUtils
import com.agrilink.app.utils.hide
import com.agrilink.app.utils.show
import com.agrilink.app.utils.showSnackbar
import com.agrilink.app.utils.toast
import com.agrilink.app.utils.trimText
import com.agrilink.app.viewmodels.AuthViewModel
import com.google.firebase.messaging.FirebaseMessaging

/**
 * LoginActivity handles user authentication.
 * Routes to the appropriate dashboard based on user role after login.
 */
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()
    private lateinit var prefManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefManager = PreferenceManager(this)

        setupClickListeners()
        observeViewModel()
    }

    /**
     * Sets up all button and link click listeners.
     */
    private fun setupClickListeners() {
        // Login button
        binding.btnLogin.setOnClickListener {
            if (validateInputs()) {
                val email = binding.etEmail.trimText()
                val password = binding.etPassword.trimText()
                authViewModel.login(email, password)
            }
        }

        // Register link
        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Forgot password link
        binding.tvForgotPassword.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }

    /**
     * Observes the login state LiveData and updates UI accordingly.
     */
    private fun observeViewModel() {
        authViewModel.loginState.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.show()
                    binding.btnLogin.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.hide()
                    binding.btnLogin.isEnabled = true

                    val user = resource.data
                    // Save session data to SharedPreferences
                    prefManager.userId = user.uid
                    prefManager.userRole = user.role

                    // Register FCM token for push notifications
                    FirebaseMessaging.getInstance().token.addOnSuccessListener { token ->
                        authViewModel.updateFcmToken(user.uid, token)
                    }

                    navigateToDashboard(user.role)
                }
                is Resource.Error -> {
                    binding.progressBar.hide()
                    binding.btnLogin.isEnabled = true
                    binding.root.showSnackbar(resource.message)
                }
            }
        }
    }

    /**
     * Validates email and password fields before submitting.
     */
    private fun validateInputs(): Boolean {
        val emailValid = ValidationUtils.validateEmail(
            binding.emailLayout, binding.etEmail.trimText()
        )
        val passwordValid = ValidationUtils.validatePassword(
            binding.passwordLayout, binding.etPassword.trimText()
        )
        return emailValid && passwordValid
    }

    /**
     * Routes to the correct main activity based on user role.
     */
    private fun navigateToDashboard(role: String) {
        val intent = when (role) {
            Constants.ROLE_FARMER -> Intent(this, FarmerMainActivity::class.java)
            Constants.ROLE_OWNER -> Intent(this, OwnerMainActivity::class.java)
            Constants.ROLE_ADMIN -> Intent(this, AdminMainActivity::class.java)
            else -> {
                toast(getString(R.string.invalid_role))
                return
            }
        }
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
