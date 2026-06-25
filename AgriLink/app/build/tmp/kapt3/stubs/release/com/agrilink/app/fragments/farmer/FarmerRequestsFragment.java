package com.agrilink.app.fragments.farmer;

/**
 * FarmerRequestsFragment shows all of the farmer's booking requests.
 * Filtered by status tabs: All, Active, Completed, Cancelled.
 * Farmers can cancel pending bookings and rate completed ones.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001bH\u0002J$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010\'\u001a\u00020\u001bH\u0016J\u001a\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0007H\u0002J\b\u0010,\u001a\u00020\u001bH\u0002J\b\u0010-\u001a\u00020\u001bH\u0002J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0010\u0010/\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0010\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u000202H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2 = {"Lcom/agrilink/app/fragments/farmer/FarmerRequestsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/agrilink/app/databinding/FragmentFarmerRequestsBinding;", "allBookings", "", "Lcom/agrilink/app/models/Booking;", "binding", "getBinding", "()Lcom/agrilink/app/databinding/FragmentFarmerRequestsBinding;", "bookingAdapter", "Lcom/agrilink/app/adapters/BookingAdapter;", "bookingViewModel", "Lcom/agrilink/app/viewmodels/BookingViewModel;", "getBookingViewModel", "()Lcom/agrilink/app/viewmodels/BookingViewModel;", "bookingViewModel$delegate", "Lkotlin/Lazy;", "notificationViewModel", "Lcom/agrilink/app/viewmodels/NotificationViewModel;", "getNotificationViewModel", "()Lcom/agrilink/app/viewmodels/NotificationViewModel;", "notificationViewModel$delegate", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "filterBookings", "", "filter", "", "observeBookings", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "openChat", "booking", "setupRecyclerView", "setupTabFilter", "showCancelDialog", "showRatingDialog", "toggleEmptyState", "isEmpty", "", "app_release"})
public final class FarmerRequestsFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.databinding.FragmentFarmerRequestsBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookingViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy notificationViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.adapters.BookingAdapter bookingAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.agrilink.app.models.Booking> allBookings;
    
    public FarmerRequestsFragment() {
        super();
    }
    
    private final com.agrilink.app.databinding.FragmentFarmerRequestsBinding getBinding() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.BookingViewModel getBookingViewModel() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.NotificationViewModel getNotificationViewModel() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupRecyclerView() {
    }
    
    /**
     * Sets up the filter tab buttons: All, Active, Completed.
     */
    private final void setupTabFilter() {
    }
    
    private final void filterBookings(java.lang.String filter) {
    }
    
    private final void observeBookings() {
    }
    
    private final void toggleEmptyState(boolean isEmpty) {
    }
    
    /**
     * Shows a confirmation dialog before cancelling a booking.
     */
    private final void showCancelDialog(com.agrilink.app.models.Booking booking) {
    }
    
    /**
     * Shows the rating dialog for completed bookings.
     */
    private final void showRatingDialog(com.agrilink.app.models.Booking booking) {
    }
    
    private final void openChat(com.agrilink.app.models.Booking booking) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}