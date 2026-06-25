package com.agrilink.app.fragments.farmer;

/**
 * FarmerHomeFragment is the main dashboard for farmers.
 * Shows summary stats, search filters, and the list of available tractors.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\'H\u0016J\b\u0010(\u001a\u00020\u001dH\u0016J\u001a\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010\'H\u0016J\b\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001dH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006-"}, d2 = {"Lcom/agrilink/app/fragments/farmer/FarmerHomeFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/agrilink/app/databinding/FragmentFarmerHomeBinding;", "binding", "getBinding", "()Lcom/agrilink/app/databinding/FragmentFarmerHomeBinding;", "bookingViewModel", "Lcom/agrilink/app/viewmodels/BookingViewModel;", "getBookingViewModel", "()Lcom/agrilink/app/viewmodels/BookingViewModel;", "bookingViewModel$delegate", "Lkotlin/Lazy;", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "tractorAdapter", "Lcom/agrilink/app/adapters/TractorAdapter;", "tractorViewModel", "Lcom/agrilink/app/viewmodels/TractorViewModel;", "getTractorViewModel", "()Lcom/agrilink/app/viewmodels/TractorViewModel;", "tractorViewModel$delegate", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "loadDashboardStats", "", "loadUserName", "observeViewModel", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "setupSearchFilters", "setupTractorList", "app_release"})
public final class FarmerHomeFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.databinding.FragmentFarmerHomeBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy tractorViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookingViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.adapters.TractorAdapter tractorAdapter;
    
    public FarmerHomeFragment() {
        super();
    }
    
    private final com.agrilink.app.databinding.FragmentFarmerHomeBinding getBinding() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.TractorViewModel getTractorViewModel() {
        return null;
    }
    
    private final com.agrilink.app.viewmodels.BookingViewModel getBookingViewModel() {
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
    
    /**
     * Loads the farmer's name for the welcome card.
     */
    private final void loadUserName() {
    }
    
    /**
     * Sets up county and tractor type filter dropdowns.
     */
    private final void setupSearchFilters() {
    }
    
    private final void setupTractorList() {
    }
    
    private final void loadDashboardStats() {
    }
    
    private final void observeViewModel() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}