package com.agrilink.app.repositories;

/**
 * BookingRepository manages all booking-related Firebase operations.
 * Create, update status, cancel, and fetch bookings.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00140\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00140\u00060\u00182\u0006\u0010\u0019\u001a\u00020\tJ \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00140\u00060\u00182\u0006\u0010\u001b\u001a\u00020\tJ(\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00140\u00060\u00182\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"Lcom/agrilink/app/repositories/BookingRepository;", "", "()V", "database", "Lcom/google/firebase/database/DatabaseReference;", "acceptBooking", "Lcom/agrilink/app/utils/Resource;", "", "bookingId", "", "tractorId", "tractorName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelBooking", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createBooking", "booking", "Lcom/agrilink/app/models/Booking;", "(Lcom/agrilink/app/models/Booking;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBookings", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookingById", "getFarmerBookings", "Lkotlinx/coroutines/flow/Flow;", "farmerId", "getOwnerBookings", "ownerId", "getOwnerBookingsByStatus", "status", "markBookingAsRated", "updateBookingStatus", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class BookingRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.DatabaseReference database = null;
    
    public BookingRepository() {
        super();
    }
    
    /**
     * Creates a new booking in Firebase.
     * Returns the generated bookingId on success.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createBooking(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Booking booking, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Updates booking status and timestamps.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateBookingStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Assigns a tractor to a booking (changes status to "assigned").
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object acceptBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorName, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Cancels a booking (only if status is pending).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object cancelBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Fetches a single booking by ID.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBookingById(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<com.agrilink.app.models.Booking>> $completion) {
        return null;
    }
    
    /**
     * Real-time listener for a farmer's bookings.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getFarmerBookings(@org.jetbrains.annotations.NotNull()
    java.lang.String farmerId) {
        return null;
    }
    
    /**
     * Real-time listener for an owner's incoming bookings.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getOwnerBookings(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId) {
        return null;
    }
    
    /**
     * Fetches bookings filtered by status for an owner.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Booking>>> getOwnerBookingsByStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId, @org.jetbrains.annotations.NotNull()
    java.lang.String status) {
        return null;
    }
    
    /**
     * Marks a booking as rated.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markBookingAsRated(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Admin: Gets all bookings in the system.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAllBookings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<? extends java.util.List<com.agrilink.app.models.Booking>>> $completion) {
        return null;
    }
}