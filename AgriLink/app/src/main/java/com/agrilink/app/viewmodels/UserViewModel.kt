package com.agrilink.app.viewmodels

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.User
import com.agrilink.app.repositories.UserRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * UserViewModel manages user profile operations — update profile,
 * upload image, favorites management.
 */
class UserViewModel : ViewModel() {

    private val userRepository = UserRepository()

    private val _updateProfileState = MutableLiveData<Resource<User>>()
    val updateProfileState: LiveData<Resource<User>> = _updateProfileState

    private val _uploadImageState = MutableLiveData<Resource<String>>()
    val uploadImageState: LiveData<Resource<String>> = _uploadImageState

    private val _userDetail = MutableLiveData<Resource<User>>()
    val userDetail: LiveData<Resource<User>> = _userDetail

    private val _allUsers = MutableLiveData<Resource<List<User>>>()
    val allUsers: LiveData<Resource<List<User>>> = _allUsers

    private val _favoriteState = MutableLiveData<Resource<Boolean>>()
    val favoriteState: LiveData<Resource<Boolean>> = _favoriteState

    private val _favorites = MutableLiveData<Resource<List<String>>>()
    val favorites: LiveData<Resource<List<String>>> = _favorites

    /**
     * Updates the user's profile information.
     */
    fun updateProfile(user: User) {
        _updateProfileState.value = Resource.Loading
        viewModelScope.launch {
            _updateProfileState.value = userRepository.updateProfile(user)
        }
    }

    /**
     * Uploads a profile image to Firebase Storage.
     */
    fun uploadProfileImage(uid: String, imageUri: Uri) {
        _uploadImageState.value = Resource.Loading
        viewModelScope.launch {
            _uploadImageState.value = userRepository.uploadProfileImage(uid, imageUri)
        }
    }

    /**
     * Loads a user's details by UID.
     */
    fun loadUser(uid: String) {
        _userDetail.value = Resource.Loading
        viewModelScope.launch {
            _userDetail.value = userRepository.getUserById(uid)
        }
    }

    /**
     * Admin: Loads all users in the system.
     */
    fun loadAllUsers() {
        _allUsers.value = Resource.Loading
        viewModelScope.launch {
            _allUsers.value = userRepository.getAllUsers()
        }
    }

    /**
     * Admin: Suspends or un-suspends a user account.
     */
    fun setUserSuspended(uid: String, suspended: Boolean) {
        viewModelScope.launch {
            userRepository.setUserSuspended(uid, suspended)
        }
    }

    /**
     * Toggles a tractor in the farmer's favorites list.
     */
    fun toggleFavorite(userId: String, tractorId: String, isFavorite: Boolean) {
        viewModelScope.launch {
            _favoriteState.value = userRepository.toggleFavorite(userId, tractorId, isFavorite)
        }
    }

    /**
     * Loads the user's list of favorite tractor IDs.
     */
    fun loadFavorites(userId: String) {
        viewModelScope.launch {
            _favorites.value = userRepository.getFavorites(userId)
        }
    }
}
