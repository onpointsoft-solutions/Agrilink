package com.agrilink.app.viewmodels;

/**
 * UserViewModel manages user profile operations — update profile,
 * upload image, favorites management.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000bJ\u0016\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\tJ\u001e\u0010\'\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\tJ\u000e\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0007J\u0016\u0010,\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/"}, d2 = {"Lcom/agrilink/app/viewmodels/UserViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_allUsers", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "", "Lcom/agrilink/app/models/User;", "_favoriteState", "", "_favorites", "", "_updateProfileState", "_uploadImageState", "_userDetail", "allUsers", "Landroidx/lifecycle/LiveData;", "getAllUsers", "()Landroidx/lifecycle/LiveData;", "favoriteState", "getFavoriteState", "favorites", "getFavorites", "updateProfileState", "getUpdateProfileState", "uploadImageState", "getUploadImageState", "userDetail", "getUserDetail", "userRepository", "Lcom/agrilink/app/repositories/UserRepository;", "loadAllUsers", "", "loadFavorites", "userId", "loadUser", "uid", "setUserSuspended", "suspended", "toggleFavorite", "tractorId", "isFavorite", "updateProfile", "user", "uploadProfileImage", "imageUri", "Landroid/net/Uri;", "app_release"})
public final class UserViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> _updateProfileState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> updateProfileState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.String>> _uploadImageState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> uploadImageState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> _userDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> userDetail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.User>>> _allUsers = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.User>>> allUsers = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _favoriteState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> favoriteState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.util.List<java.lang.String>>> _favorites = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<java.lang.String>>> favorites = null;
    
    public UserViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> getUpdateProfileState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.String>> getUploadImageState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<com.agrilink.app.models.User>> getUserDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.User>>> getAllUsers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getFavoriteState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<java.lang.String>>> getFavorites() {
        return null;
    }
    
    /**
     * Updates the user's profile information.
     */
    public final void updateProfile(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.User user) {
    }
    
    /**
     * Uploads a profile image to Firebase Storage.
     */
    public final void uploadProfileImage(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, @org.jetbrains.annotations.NotNull()
    android.net.Uri imageUri) {
    }
    
    /**
     * Loads a user's details by UID.
     */
    public final void loadUser(@org.jetbrains.annotations.NotNull()
    java.lang.String uid) {
    }
    
    /**
     * Admin: Loads all users in the system.
     */
    public final void loadAllUsers() {
    }
    
    /**
     * Admin: Suspends or un-suspends a user account.
     */
    public final void setUserSuspended(@org.jetbrains.annotations.NotNull()
    java.lang.String uid, boolean suspended) {
    }
    
    /**
     * Toggles a tractor in the farmer's favorites list.
     */
    public final void toggleFavorite(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String tractorId, boolean isFavorite) {
    }
    
    /**
     * Loads the user's list of favorite tractor IDs.
     */
    public final void loadFavorites(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
    }
}