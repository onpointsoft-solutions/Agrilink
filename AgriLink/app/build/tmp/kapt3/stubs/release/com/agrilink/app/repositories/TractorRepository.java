package com.agrilink.app.repositories;

/**
 * TractorRepository handles all tractor-related Firebase operations.
 * CRUD operations for tractors, image upload, search and filtering.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0011\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00150\b0\u0014J \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00150\b0\u00142\u0006\u0010\u0017\u001a\u00020\tJ\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u0011\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u0012JL\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00150\b2\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010!J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010$J&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ,\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020)H\u0086@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/agrilink/app/repositories/TractorRepository;", "", "()V", "database", "Lcom/google/firebase/database/DatabaseReference;", "storage", "Lcom/google/firebase/storage/StorageReference;", "addTractor", "Lcom/agrilink/app/utils/Resource;", "", "tractor", "Lcom/agrilink/app/models/Tractor;", "imageUri", "Landroid/net/Uri;", "(Lcom/agrilink/app/models/Tractor;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTractor", "", "tractorId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllAvailableTractors", "Lkotlinx/coroutines/flow/Flow;", "", "getOwnerTractors", "ownerId", "getTractorById", "searchTractors", "county", "tractorType", "maxPrice", "", "minRating", "", "availableOnly", "(Ljava/lang/String;Ljava/lang/String;DFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAvailability", "available", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTractor", "updateTractorRating", "newRating", "totalRatings", "", "(Ljava/lang/String;FILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class TractorRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.DatabaseReference database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.storage.StorageReference storage = null;
    
    public TractorRepository() {
        super();
    }
    
    /**
     * Adds a new tractor to Firebase.
     * Returns the generated tractorId on success.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addTractor(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Tractor tractor, @org.jetbrains.annotations.Nullable()
    android.net.Uri imageUri, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.String>> $completion) {
        return null;
    }
    
    /**
     * Updates an existing tractor's information.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTractor(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Tractor tractor, @org.jetbrains.annotations.Nullable()
    android.net.Uri imageUri, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Deletes a tractor from Firebase (also removes image from Storage).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteTractor(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Sets a tractor's availability status.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setAvailability(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, boolean available, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Fetches a single tractor by ID.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTractorById(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<com.agrilink.app.models.Tractor>> $completion) {
        return null;
    }
    
    /**
     * Fetches all tractors owned by a specific owner.
     * Returns a real-time Flow for live updates.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> getOwnerTractors(@org.jetbrains.annotations.NotNull()
    java.lang.String ownerId) {
        return null;
    }
    
    /**
     * Fetches all available tractors for farmers to browse.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Tractor>>> getAllAvailableTractors() {
        return null;
    }
    
    /**
     * Searches tractors by county and/or tractor type.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchTractors(@org.jetbrains.annotations.NotNull()
    java.lang.String county, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorType, double maxPrice, float minRating, boolean availableOnly, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<? extends java.util.List<com.agrilink.app.models.Tractor>>> $completion) {
        return null;
    }
    
    /**
     * Updates a tractor's rating after a new review is submitted.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTractorRating(@org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, float newRating, int totalRatings, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
}