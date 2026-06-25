package com.agrilink.app.activities;

/**
 * BookingActivity lets a farmer submit a tractor service booking request.
 * Includes service type, farm size, date picker, and description.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u001cH\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0013H\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J\b\u0010%\u001a\u00020\u001cH\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\b\u0010\'\u001a\u00020\u001cH\u0002J\b\u0010(\u001a\u00020)H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006*"}, d2 = {"Lcom/agrilink/app/activities/BookingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityBookingBinding;", "bookingViewModel", "Lcom/agrilink/app/viewmodels/BookingViewModel;", "getBookingViewModel", "()Lcom/agrilink/app/viewmodels/BookingViewModel;", "bookingViewModel$delegate", "Lkotlin/Lazy;", "notificationViewModel", "Lcom/agrilink/app/viewmodels/NotificationViewModel;", "getNotificationViewModel", "()Lcom/agrilink/app/viewmodels/NotificationViewModel;", "notificationViewModel$delegate", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "selectedDate", "", "tractor", "Lcom/agrilink/app/models/Tractor;", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "loadFarmerProfile", "", "observeViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateTractorInfo", "sendOwnerNotification", "bookingId", "setupDatePicker", "setupDropdowns", "setupToolbar", "submitBooking", "validateInputs", "", "app_release"})
public final class BookingActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityBookingBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookingViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy notificationViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.models.Tractor tractor;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String selectedDate = "";
    
    public BookingActivity() {
        super();
    }
    
    private final com.agrilink.app.viewmodels.BookingViewModel getBookingViewModel() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.NotificationViewModel getNotificationViewModel() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.UserViewModel getUserViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToolbar() {
    }
    
    /**
     * Populates the tractor information summary card.
     */
    private final void populateTractorInfo() {
    }
    
    /**
     * Loads the farmer's saved county as default.
     */
    private final void loadFarmerProfile() {
    }
    
    private final void setupDropdowns() {
    }
    
    /**
     * Sets up the date picker dialog for preferred date selection.
     */
    private final void setupDatePicker() {
    }
    
    /**
     * Validates all booking form fields.
     */
    private final boolean validateInputs() {
        return false;
    }
    
    /**
     * Creates the Booking object and submits it via ViewModel.
     */
    private final void submitBooking() {
    }
    
    private final void observeViewModel() {
    }
    
    /**
     * Sends an in-app notification to the tractor owner about the new booking.
     */
    private final void sendOwnerNotification(java.lang.String bookingId) {
    }
}