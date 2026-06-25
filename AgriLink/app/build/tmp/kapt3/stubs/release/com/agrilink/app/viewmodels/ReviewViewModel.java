package com.agrilink.app.viewmodels;

/**
 * ReviewViewModel manages rating and review operations.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00050\n2\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00050\n2\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/agrilink/app/viewmodels/ReviewViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_submitReviewState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "", "reviewRepository", "Lcom/agrilink/app/repositories/ReviewRepository;", "submitReviewState", "Landroidx/lifecycle/LiveData;", "getSubmitReviewState", "()Landroidx/lifecycle/LiveData;", "getOwnerReviews", "", "Lcom/agrilink/app/models/Review;", "ownerId", "", "getTractorReviews", "tractorId", "submitReview", "", "review", "app_release"})
public final class ReviewViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.ReviewRepository reviewRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _submitReviewState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> submitReviewState = null;
    
    public ReviewViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getSubmitReviewState() {
        return null;
    }
    
    /**
     * Returns a real-time LiveData stream of reviews for a tractor.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Review>>> getTractorReviews(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId) {
        return null;
    }
    
    /**
     * Returns a real-time LiveData stream of all reviews for an owner.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Review>>> getOwnerReviews(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId) {
        return null;
    }
    
    /**
     * Submits a new review and automatically recalculates average rating.
     */
    public final void submitReview(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Review review) {
    }
}