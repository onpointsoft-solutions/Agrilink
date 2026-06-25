package com.agrilink.app.activities;

/**
 * ProfileActivity lets all users view and edit their profile information.
 * Supports profile image upload to Firebase Storage.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0002J\b\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006#"}, d2 = {"Lcom/agrilink/app/activities/ProfileActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityProfileBinding;", "currentUser", "Lcom/agrilink/app/models/User;", "imagePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "Lkotlin/Lazy;", "loadUserProfile", "", "observeViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openImagePicker", "populateFields", "user", "saveProfile", "setupClickListeners", "setupDropdown", "setupToolbar", "showLogoutDialog", "validateInputs", "", "app_release"})
public final class ProfileActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityProfileBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.models.User currentUser;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> imagePickerLauncher = null;
    
    public ProfileActivity() {
        super();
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
    
    private final void setupDropdown() {
    }
    
    private final void loadUserProfile() {
    }
    
    private final void observeViewModel() {
    }
    
    private final void populateFields(com.agrilink.app.models.User user) {
    }
    
    private final void setupClickListeners() {
    }
    
    private final void openImagePicker() {
    }
    
    private final void saveProfile() {
    }
    
    private final void showLogoutDialog() {
    }
    
    private final boolean validateInputs() {
        return false;
    }
}