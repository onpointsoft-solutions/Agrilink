package com.agrilink.app.viewmodels;

/**
 * BookingViewModel manages all booking operations for both farmers and owners.
 * Exposes LiveData for UI state management.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0006J \u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u00050\f2\u0006\u0010\u001f\u001a\u00020\bJ \u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u00050\f2\u0006\u0010!\u001a\u00020\bJ(\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u00050\f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bJ\u000e\u0010$\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010%\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bJ\u0016\u0010&\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e\u00a8\u0006\'"}, d2 = {"Lcom/agrilink/app/viewmodels/BookingViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_bookingDetail", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "Lcom/agrilink/app/models/Booking;", "_createBookingState", "", "_updateStatusState", "", "bookingDetail", "Landroidx/lifecycle/LiveData;", "getBookingDetail", "()Landroidx/lifecycle/LiveData;", "bookingRepository", "Lcom/agrilink/app/repositories/BookingRepository;", "createBookingState", "getCreateBookingState", "updateStatusState", "getUpdateStatusState", "acceptBooking", "", "bookingId", "tractorId", "tractorName", "cancelBooking", "createBooking", "booking", "getFarmerBookings", "", "farmerId", "getOwnerBookings", "ownerId", "getOwnerBookingsByStatus", "status", "loadBookingDetail", "markBookingAsRated", "updateBookingStatus", "app_release"})
public final class BookingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.BookingRepository bookingRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.String>> _createBookingState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> createBookingState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _updateStatusState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> updateStatusState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Booking>> _bookingDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Booking>> bookingDetail = null;
    
    public BookingViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> getCreateBookingState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getUpdateStatusState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Booking>> getBookingDetail() {
        return null;
    }
    
    /**
     * Creates a new booking request from a farmer.
     */
    public final void createBooking(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Booking booking) {
    }
    
    /**
     * Returns a real-time stream of all bookings for a farmer.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getFarmerBookings(@org.jetbrains.annotations.NotNull()
    java.lang.String farmerId) {
        return null;
    }
    
    /**
     * Returns a real-time stream of all bookings for an owner.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getOwnerBookings(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId) {
        return null;
    }
    
    /**
     * Returns a real-time stream of bookings filtered by status.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getOwnerBookingsByStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
    
    /**
     * Updates the status of a booking (accept, reject, start, complete).
     */
    public final void updateBookingStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
    }
    
    /**
     * Owner accepts a booking and assigns their tractor.
     */
    public final void acceptBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorName) {
    }
    
    /**
     * Farmer cancels a pending booking.
     */
    public final void cancelBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId) {
    }
    
    /**
     * Loads a single booking's full details.
     */
    public final void loadBookingDetail(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId) {
    }
    
    /**
     * Marks a booking as rated after the farmer submits a review.
     */
    public final void markBookingAsRated(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId) {
    }
}