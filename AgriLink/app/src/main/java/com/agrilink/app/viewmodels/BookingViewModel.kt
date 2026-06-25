package com.agrilink.app.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.agrilink.app.models.Booking
import com.agrilink.app.repositories.BookingRepository
import com.agrilink.app.utils.Resource
import kotlinx.coroutines.launch

/**
 * BookingViewModel manages all booking operations for both farmers and owners.
 * Exposes LiveData for UI state management.
 */
class BookingViewModel : ViewModel() {

    private val bookingRepository = BookingRepository()

    // -------- Create Booking --------
    private val _createBookingState = MutableLiveData<Resource<String>>()
    val createBookingState: LiveData<Resource<String>> = _createBookingState

    // -------- Status Update --------
    private val _updateStatusState = MutableLiveData<Resource<Boolean>>()
    val updateStatusState: LiveData<Resource<Boolean>> = _updateStatusState

    // -------- Booking Detail --------
    private val _bookingDetail = MutableLiveData<Resource<Booking>>()
    val bookingDetail: LiveData<Resource<Booking>> = _bookingDetail

    /**
     * Creates a new booking request from a farmer.
     */
    fun createBooking(booking: Booking) {
        _createBookingState.value = Resource.Loading
        viewModelScope.launch {
            _createBookingState.value = bookingRepository.createBooking(booking)
        }
    }

    /**
     * Returns a real-time stream of all bookings for a farmer.
     */
    fun getFarmerBookings(farmerId: String) =
        bookingRepository.getFarmerBookings(farmerId).asLiveData()

    /**
     * Returns a real-time stream of all bookings for an owner.
     */
    fun getOwnerBookings(ownerId: String) =
        bookingRepository.getOwnerBookings(ownerId).asLiveData()

    /**
     * Returns a real-time stream of bookings filtered by status.
     */
    fun getOwnerBookingsByStatus(ownerId: String, status: String) =
        bookingRepository.getOwnerBookingsByStatus(ownerId, status).asLiveData()

    /**
     * Updates the status of a booking (accept, reject, start, complete).
     */
    fun updateBookingStatus(bookingId: String, status: String) {
        _updateStatusState.value = Resource.Loading
        viewModelScope.launch {
            _updateStatusState.value = bookingRepository.updateBookingStatus(bookingId, status)
        }
    }

    /**
     * Owner accepts a booking and assigns their tractor.
     */
    fun acceptBooking(bookingId: String, tractorId: String, tractorName: String) {
        _updateStatusState.value = Resource.Loading
        viewModelScope.launch {
            _updateStatusState.value = bookingRepository.acceptBooking(bookingId, tractorId, tractorName)
        }
    }

    /**
     * Farmer cancels a pending booking.
     */
    fun cancelBooking(bookingId: String) {
        _updateStatusState.value = Resource.Loading
        viewModelScope.launch {
            _updateStatusState.value = bookingRepository.cancelBooking(bookingId)
        }
    }

    /**
     * Loads a single booking's full details.
     */
    fun loadBookingDetail(bookingId: String) {
        _bookingDetail.value = Resource.Loading
        viewModelScope.launch {
            _bookingDetail.value = bookingRepository.getBookingById(bookingId)
        }
    }

    /**
     * Marks a booking as rated after the farmer submits a review.
     */
    fun markBookingAsRated(bookingId: String) {
        viewModelScope.launch {
            bookingRepository.markBookingAsRated(bookingId)
        }
    }
}
