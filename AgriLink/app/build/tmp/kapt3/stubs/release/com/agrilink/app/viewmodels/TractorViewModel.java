package com.agrilink.app.viewmodels;

/**
 * TractorViewModel manages tractor data for both Farmers (browsing)
 * and Owners (managing their fleet).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\tJ\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00050\u000fJ \u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00050\u000f2\u0006\u0010%\u001a\u00020\tJ\u000e\u0010&\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\tJ8\u0010\'\u001a\u00020\u001d2\b\b\u0002\u0010(\u001a\u00020\t2\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020\u0006J\u0016\u0010/\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\t2\u0006\u00100\u001a\u00020\u0006J\u0018\u00101\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R#\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2 = {"Lcom/agrilink/app/viewmodels/TractorViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_availabilityState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "", "_deleteTractorState", "_saveTractorState", "", "_searchResults", "", "Lcom/agrilink/app/models/Tractor;", "_tractorDetail", "availabilityState", "Landroidx/lifecycle/LiveData;", "getAvailabilityState", "()Landroidx/lifecycle/LiveData;", "deleteTractorState", "getDeleteTractorState", "saveTractorState", "getSaveTractorState", "searchResults", "getSearchResults", "tractorDetail", "getTractorDetail", "tractorRepository", "Lcom/agrilink/app/repositories/TractorRepository;", "addTractor", "", "tractor", "imageUri", "Landroid/net/Uri;", "deleteTractor", "tractorId", "getAllAvailableTractors", "getOwnerTractors", "ownerId", "loadTractorDetail", "searchTractors", "county", "tractorType", "maxPrice", "", "minRating", "", "availableOnly", "setAvailability", "available", "updateTractor", "app_release"})
public final class TractorViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.TractorRepository tractorRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.String>> _saveTractorState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> saveTractorState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _deleteTractorState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> deleteTractorState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Tractor>> _tractorDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Tractor>> tractorDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> _searchResults = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> searchResults = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _availabilityState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> availabilityState = null;
    
    public TractorViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> getSaveTractorState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getDeleteTractorState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.Tractor>> getTractorDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> getSearchResults() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getAvailabilityState() {
        return null;
    }
    
    /**
     * Returns a LiveData stream of all available tractors (for farmer browsing).
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> getAllAvailableTractors() {
        return null;
    }
    
    /**
     * Returns a LiveData stream of tractors owned by a specific owner.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> getOwnerTractors(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId) {
        return null;
    }
    
    /**
     * Adds a new tractor to Firebase with optional image.
     */
    public final void addTractor(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Tractor tractor, @org.jetbrains.annotations.Nullable()
    android.net.Uri imageUri) {
    }
    
    /**
     * Updates an existing tractor's information.
     */
    public final void updateTractor(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Tractor tractor, @org.jetbrains.annotations.Nullable()
    android.net.Uri imageUri) {
    }
    
    /**
     * Deletes a tractor from Firebase.
     */
    public final void deleteTractor(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId) {
    }
    
    /**
     * Loads a single tractor's full details.
     */
    public final void loadTractorDetail(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId) {
    }
    
    /**
     * Searches tractors by filters — county, type, price, rating.
     */
    public final void searchTractors(@org.jetbrains.annotations.NotNull()
    java.lang.String county, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorType, double maxPrice, float minRating, boolean availableOnly) {
    }
    
    /**
     * Sets a tractor's availability status.
     */
    public final void setAvailability(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, boolean available) {
    }
}