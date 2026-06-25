package com.agrilink.app.fragments.owner;

/**
 * OwnerHomeFragment is the main dashboard for tractor owners.
 * Shows pending requests, today's jobs, and total earnings summary.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J$\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010\'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010+\u001a\u00020\u001dH\u0016J\u001a\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\u0010\u00101\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0019\u0010\u001a\u00a8\u00062"}, d2 = {"Lcom/agrilink/app/fragments/owner/OwnerHomeFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/agrilink/app/databinding/FragmentOwnerHomeBinding;", "binding", "getBinding", "()Lcom/agrilink/app/databinding/FragmentOwnerHomeBinding;", "bookingViewModel", "Lcom/agrilink/app/viewmodels/BookingViewModel;", "getBookingViewModel", "()Lcom/agrilink/app/viewmodels/BookingViewModel;", "bookingViewModel$delegate", "Lkotlin/Lazy;", "notificationViewModel", "Lcom/agrilink/app/viewmodels/NotificationViewModel;", "getNotificationViewModel", "()Lcom/agrilink/app/viewmodels/NotificationViewModel;", "notificationViewModel$delegate", "pendingAdapter", "Lcom/agrilink/app/adapters/BookingAdapter;", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "acceptBooking", "", "booking", "Lcom/agrilink/app/models/Booking;", "completeJob", "loadOwnerName", "observeBookings", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "openChat", "rejectBooking", "setupPendingList", "startJob", "app_release"})
public final class OwnerHomeFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.databinding.FragmentOwnerHomeBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookingViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy notificationViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.adapters.BookingAdapter pendingAdapter;
    
    public OwnerHomeFragment() {
        super();
    }
    
    private final com.agrilink.app.databinding.FragmentOwnerHomeBinding getBinding() {
        return null;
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
    
    private final void loadOwnerName() {
    }
    
    /**
     * Sets up the RecyclerView for pending booking requests.
     * Owners can accept or reject directly from the dashboard.
     */
    private final void setupPendingList() {
    }
    
    private final void observeBookings() {
    }
    
    private final void acceptBooking(com.agrilink.app.models.Booking booking) {
    }
    
    private final void rejectBooking(com.agrilink.app.models.Booking booking) {
    }
    
    private final void startJob(com.agrilink.app.models.Booking booking) {
    }
    
    private final void completeJob(com.agrilink.app.models.Booking booking) {
    }
    
    private final void openChat(com.agrilink.app.models.Booking booking) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}