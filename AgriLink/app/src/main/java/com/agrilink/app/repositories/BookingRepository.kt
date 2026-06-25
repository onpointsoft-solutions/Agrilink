package com.agrilink.app.repositories

import com.agrilink.app.models.Booking
import com.agrilink.app.models.BookingStatus
import com.agrilink.app.utils.Constants
import com.agrilink.app.utils.Resource
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * BookingRepository manages all booking-related Firebase operations.
 * Create, update status, cancel, and fetch bookings.
 */
class BookingRepository {

    private val database = FirebaseDatabase.getInstance().reference

    /**
     * Creates a new booking in Firebase.
     * Returns the generated bookingId on success.
     */
    suspend fun createBooking(booking: Booking): Resource<String> {
        return try {
            val bookingId = database.child(Constants.DB_BOOKINGS).push().key
                ?: return Resource.Error("Failed to generate booking ID")

            val newBooking = booking.copy(
                bookingId = bookingId,
                status = BookingStatus.PENDING,
                createdAt = System.currentTimeMillis()
            )
            database.child(Constants.DB_BOOKINGS).child(bookingId).setValue(newBooking).await()
            Resource.Success(bookingId)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to create booking")
        }
    }

    /**
     * Updates booking status and timestamps.
     */
    suspend fun updateBookingStatus(bookingId: String, status: String): Resource<Boolean> {
        return try {
            val updates = mapOf(
                "status" to status,
                "updatedAt" to System.currentTimeMillis()
            )
            database.child(Constants.DB_BOOKINGS).child(bookingId).updateChildren(updates).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to update booking status")
        }
    }

    /**
     * Assigns a tractor to a booking (changes status to "assigned").
     */
    suspend fun acceptBooking(bookingId: String, tractorId: String, tractorName: String): Resource<Boolean> {
        return try {
            val updates = mapOf(
                "status" to BookingStatus.ACCEPTED,
                "tractorId" to tractorId,
                "tractorName" to tractorName,
                "updatedAt" to System.currentTimeMillis()
            )
            database.child(Constants.DB_BOOKINGS).child(bookingId).updateChildren(updates).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to accept booking")
        }
    }

    /**
     * Cancels a booking (only if status is pending).
     */
    suspend fun cancelBooking(bookingId: String): Resource<Boolean> {
        return updateBookingStatus(bookingId, BookingStatus.CANCELLED)
    }

    /**
     * Fetches a single booking by ID.
     */
    suspend fun getBookingById(bookingId: String): Resource<Booking> {
        return try {
            val snapshot = database.child(Constants.DB_BOOKINGS).child(bookingId).get().await()
            val booking = snapshot.getValue(Booking::class.java)
                ?: return Resource.Error("Booking not found")
            Resource.Success(booking)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load booking")
        }
    }

    /**
     * Real-time listener for a farmer's bookings.
     */
    fun getFarmerBookings(farmerId: String): Flow<Resource<List<Booking>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val bookings = snapshot.children
                    .mapNotNull { it.getValue(Booking::class.java) }
                    .filter { it.farmerId == farmerId }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(bookings))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_BOOKINGS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Real-time listener for an owner's incoming bookings.
     */
    fun getOwnerBookings(ownerId: String): Flow<Resource<List<Booking>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val bookings = snapshot.children
                    .mapNotNull { it.getValue(Booking::class.java) }
                    .filter { it.ownerId == ownerId }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(bookings))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_BOOKINGS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Fetches bookings filtered by status for an owner.
     */
    fun getOwnerBookingsByStatus(ownerId: String, status: String): Flow<Resource<List<Booking>>> = callbackFlow {
        trySend(Resource.Loading)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val bookings = snapshot.children
                    .mapNotNull { it.getValue(Booking::class.java) }
                    .filter { it.ownerId == ownerId && it.status == status }
                    .sortedByDescending { it.createdAt }
                trySend(Resource.Success(bookings))
            }
            override fun onCancelled(error: DatabaseError) {
                trySend(Resource.Error(error.message))
            }
        }
        val ref = database.child(Constants.DB_BOOKINGS)
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    /**
     * Marks a booking as rated.
     */
    suspend fun markBookingAsRated(bookingId: String): Resource<Boolean> {
        return try {
            val updates = mapOf(
                "isRated" to true,
                "status" to BookingStatus.RATED,
                "updatedAt" to System.currentTimeMillis()
            )
            database.child(Constants.DB_BOOKINGS).child(bookingId).updateChildren(updates).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to mark booking as rated")
        }
    }

    /**
     * Admin: Gets all bookings in the system.
     */
    suspend fun getAllBookings(): Resource<List<Booking>> {
        return try {
            val snapshot = database.child(Constants.DB_BOOKINGS).get().await()
            val bookings = snapshot.children
                .mapNotNull { it.getValue(Booking::class.java) }
                .sortedByDescending { it.createdAt }
            Resource.Success(bookings)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed to load bookings")
        }
    }
}
