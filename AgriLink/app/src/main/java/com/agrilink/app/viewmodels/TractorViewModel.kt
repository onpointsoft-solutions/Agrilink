package com.agrilink.app.viewmodels

import android.net.Uri
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.Tractor
import com.agrilink.app.repositories.TractorRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * TractorViewModel manages tractor data for both Farmers (browsing)
 * and Owners (managing their fleet).
 */
class TractorViewModel : ViewModel() {

    private val tractorRepository = TractorRepository()

    // -------- Add/Edit Tractor --------
    private val _saveTractorState = MutableLiveData<Resource<String>>()
    val saveTractorState: LiveData<Resource<String>> = _saveTractorState

    // -------- Delete Tractor --------
    private val _deleteTractorState = MutableLiveData<Resource<Boolean>>()
    val deleteTractorState: LiveData<Resource<Boolean>> = _deleteTractorState

    // -------- Tractor Detail --------
    private val _tractorDetail = MutableLiveData<Resource<Tractor>>()
    val tractorDetail: LiveData<Resource<Tractor>> = _tractorDetail

    // -------- Search Results --------
    private val _searchResults = MutableLiveData<Resource<List<Tractor>>>()
    val searchResults: LiveData<Resource<List<Tractor>>> = _searchResults

    // -------- Availability --------
    private val _availabilityState = MutableLiveData<Resource<Boolean>>()
    val availabilityState: LiveData<Resource<Boolean>> = _availabilityState

    /**
     * Returns a LiveData stream of all available tractors (for farmer browsing).
     */
    fun getAllAvailableTractors() = tractorRepository.getAllAvailableTractors().asLiveData()

    /**
     * Returns a LiveData stream of tractors owned by a specific owner.
     */
    fun getOwnerTractors(ownerId: String) =
        tractorRepository.getOwnerTractors(ownerId).asLiveData()

    /**
     * Adds a new tractor to Firebase with optional image.
     */
    fun addTractor(tractor: Tractor, imageUri: Uri?) {
        _saveTractorState.value = Resource.Loading
        viewModelScope.launch {
            _saveTractorState.value = tractorRepository.addTractor(tractor, imageUri)
        }
    }

    /**
     * Updates an existing tractor's information.
     */
    fun updateTractor(tractor: Tractor, imageUri: Uri?) {
        _saveTractorState.value = Resource.Loading
        viewModelScope.launch {
            val result = tractorRepository.updateTractor(tractor, imageUri)
            _saveTractorState.value = when (result) {
                is Resource.Success -> Resource.Success(tractor.tractorId)
                is Resource.Error -> Resource.Error(result.message)
                else -> Resource.Loading
            }
        }
    }

    /**
     * Deletes a tractor from Firebase.
     */
    fun deleteTractor(tractorId: String) {
        _deleteTractorState.value = Resource.Loading
        viewModelScope.launch {
            _deleteTractorState.value = tractorRepository.deleteTractor(tractorId)
        }
    }

    /**
     * Loads a single tractor's full details.
     */
    fun loadTractorDetail(tractorId: String) {
        _tractorDetail.value = Resource.Loading
        viewModelScope.launch {
            _tractorDetail.value = tractorRepository.getTractorById(tractorId)
        }
    }

    /**
     * Searches tractors by filters — county, type, price, rating.
     */
    fun searchTractors(
        county: String = "",
        tractorType: String = "",
        maxPrice: Double = Double.MAX_VALUE,
        minRating: Float = 0f,
        availableOnly: Boolean = true
    ) {
        _searchResults.value = Resource.Loading
        viewModelScope.launch {
            _searchResults.value = tractorRepository.searchTractors(
                county, tractorType, maxPrice, minRating, availableOnly
            )
        }
    }

    /**
     * Sets a tractor's availability status.
     */
    fun setAvailability(tractorId: String, available: Boolean) {
        viewModelScope.launch {
            _availabilityState.value = tractorRepository.setAvailability(tractorId, available)
        }
    }
}
