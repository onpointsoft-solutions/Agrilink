package com.agrilink.app.models;

/**
 * Booking status constants to maintain consistency across the app.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/agrilink/app/models/BookingStatus;", "", "()V", "ACCEPTED", "", "ASSIGNED", "CANCELLED", "COMPLETED", "IN_PROGRESS", "PENDING", "RATED", "REJECTED", "app_release"})
public final class BookingStatus {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PENDING = "pending";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACCEPTED = "accepted";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ASSIGNED = "assigned";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String IN_PROGRESS = "in_progress";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String COMPLETED = "completed";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String CANCELLED = "cancelled";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String RATED = "rated";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String REJECTED = "rejected";
    @org.jetbrains.annotations.NotNull()
    public static final com.agrilink.app.models.BookingStatus INSTANCE = null;
    
    private BookingStatus() {
        super();
    }
}