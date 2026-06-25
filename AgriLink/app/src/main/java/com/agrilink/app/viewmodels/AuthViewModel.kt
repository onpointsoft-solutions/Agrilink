package com.agrilink.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.User
import com.agrilink.app.repositories.AuthRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * AuthViewModel manages authentication state for Login, Register,
 * Forgot Password, and session management screens.
 */
class AuthViewModel : ViewModel() {

    private val authRepository = AuthRepository()

    // -------- Registration --------
    private val _registerState = MutableLiveData<Resource<User>>()
    val registerState: LiveData<Resource<User>> = _registerState

    // -------- Login --------
    private val _loginState = MutableLiveData<Resource<User>>()
    val loginState: LiveData<Resource<User>> = _loginState

    // -------- Password Reset --------
    private val _resetState = MutableLiveData<Resource<Boolean>>()
    val resetState: LiveData<Resource<Boolean>> = _resetState

    // -------- Current User Profile --------
    private val _userProfile = MutableLiveData<Resource<User>>()
    val userProfile: LiveData<Resource<User>> = _userProfile

    /**
     * Registers a new user with email/password and saves profile to Firebase.
     */
    fun register(user: User, password: String) {
        _registerState.value = Resource.Loading
        viewModelScope.launch {
            _registerState.value = authRepository.register(user, password)
        }
    }

    /**
     * Logs in the user with email and password.
     */
    fun login(email: String, password: String) {
        _loginState.value = Resource.Loading
        viewModelScope.launch {
            _loginState.value = authRepository.login(email, password)
        }
    }

    /**
     * Sends a password reset email.
     */
    fun resetPassword(email: String) {
        _resetState.value = Resource.Loading
        viewModelScope.launch {
            _resetState.value = authRepository.resetPassword(email)
        }
    }

    /**
     * Loads the current user's profile from the database.
     */
    fun loadUserProfile(uid: String) {
        _userProfile.value = Resource.Loading
        viewModelScope.launch {
            _userProfile.value = authRepository.getUserProfile(uid)
        }
    }

    /**
     * Updates the device FCM token for this user.
     */
    fun updateFcmToken(uid: String, token: String) {
        viewModelScope.launch {
            authRepository.updateFcmToken(uid, token)
        }
    }

    /**
     * Returns the current Firebase user (null if not logged in).
     */
    fun getCurrentUser() = authRepository.currentUser

    /**
     * Checks if the user's email is verified.
     */
    fun isEmailVerified() = authRepository.isEmailVerified()

    /**
     * Signs out the current user.
     */
    fun logout() = authRepository.logout()
}
