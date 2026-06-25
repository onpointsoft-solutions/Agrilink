package com.agrilink.app.fragments.farmer;

/**
 * RatingDialogFragment is a bottom sheet dialog that allows a farmer
 * to rate and review a completed tractor service.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u001dH\u0016J\u001a\u0010\'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010)\u001a\u00020\u001dH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006+"}, d2 = {"Lcom/agrilink/app/fragments/farmer/RatingDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "_binding", "Lcom/agrilink/app/databinding/DialogRatingBinding;", "binding", "getBinding", "()Lcom/agrilink/app/databinding/DialogRatingBinding;", "booking", "Lcom/agrilink/app/models/Booking;", "bookingViewModel", "Lcom/agrilink/app/viewmodels/BookingViewModel;", "getBookingViewModel", "()Lcom/agrilink/app/viewmodels/BookingViewModel;", "bookingViewModel$delegate", "Lkotlin/Lazy;", "notificationViewModel", "Lcom/agrilink/app/viewmodels/NotificationViewModel;", "getNotificationViewModel", "()Lcom/agrilink/app/viewmodels/NotificationViewModel;", "notificationViewModel$delegate", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "reviewViewModel", "Lcom/agrilink/app/viewmodels/ReviewViewModel;", "getReviewViewModel", "()Lcom/agrilink/app/viewmodels/ReviewViewModel;", "reviewViewModel$delegate", "observeViewModel", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "submitReview", "Companion", "app_release"})
public final class RatingDialogFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.databinding.DialogRatingBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy reviewViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookingViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy notificationViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.models.Booking booking;
    @org.jetbrains.annotations.NotNull()
    public static final com.agrilink.app.fragments.farmer.RatingDialogFragment.Companion Companion = null;
    
    public RatingDialogFragment() {
        super();
    }
    
    private final com.agrilink.app.databinding.DialogRatingBinding getBinding() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.ReviewViewModel getReviewViewModel() {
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
    
    private final void submitReview() {
    }
    
    private final void observeViewModel() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/agrilink/app/fragments/farmer/RatingDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/agrilink/app/fragments/farmer/RatingDialogFragment;", "booking", "Lcom/agrilink/app/models/Booking;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.agrilink.app.fragments.farmer.RatingDialogFragment newInstance(@org.jetbrains.annotations.NotNull()
        com.agrilink.app.models.Booking booking) {
            return null;
        }
    }
}