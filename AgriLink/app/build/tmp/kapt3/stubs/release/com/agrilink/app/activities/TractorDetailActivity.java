package com.agrilink.app.activities;

/**
 * TractorDetailActivity shows the full details of a tractor —
 * images, description, pricing, owner info, and reviews.
 * Farmers can book or favorite the tractor from here.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\u0019H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006%"}, d2 = {"Lcom/agrilink/app/activities/TractorDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityTractorDetailBinding;", "isFavorite", "", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "reviewAdapter", "Lcom/agrilink/app/adapters/ReviewAdapter;", "reviewViewModel", "Lcom/agrilink/app/viewmodels/ReviewViewModel;", "getReviewViewModel", "()Lcom/agrilink/app/viewmodels/ReviewViewModel;", "reviewViewModel$delegate", "Lkotlin/Lazy;", "tractor", "Lcom/agrilink/app/models/Tractor;", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "checkFavoriteStatus", "", "tractorId", "", "observeReviews", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateTractorData", "setupClickListeners", "setupReviewsRecyclerView", "setupToolbar", "updateFavoriteIcon", "app_release"})
public final class TractorDetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityTractorDetailBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy reviewViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    private com.agrilink.app.adapters.ReviewAdapter reviewAdapter;
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.models.Tractor tractor;
    private boolean isFavorite = false;
    
    public TractorDetailActivity() {
        super();
    }
    
    private final com.agrilink.app.viewmodels.ReviewViewModel getReviewViewModel() {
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
     * Populates UI with tractor information.
     */
    private final void populateTractorData(com.agrilink.app.models.Tractor tractor) {
    }
    
    private final void setupReviewsRecyclerView() {
    }
    
    private final void observeReviews(java.lang.String tractorId) {
    }
    
    /**
     * Checks if this tractor is in the user's favorites.
     */
    private final void checkFavoriteStatus(java.lang.String tractorId) {
    }
    
    private final void updateFavoriteIcon() {
    }
    
    private final void setupClickListeners() {
    }
}