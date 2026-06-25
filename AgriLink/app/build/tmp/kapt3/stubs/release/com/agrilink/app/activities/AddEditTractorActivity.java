package com.agrilink.app.activities;

/**
 * AddEditTractorActivity allows owners to add new tractors or edit existing ones.
 * Supports image selection from gallery and uploads to Firebase Storage.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u001dH\u0002J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0006H\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002J\b\u0010\'\u001a\u00020\u001dH\u0002J\b\u0010(\u001a\u00020\u001dH\u0002J\b\u0010)\u001a\u00020*H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006+"}, d2 = {"Lcom/agrilink/app/activities/AddEditTractorActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityAddEditTractorBinding;", "editingTractor", "Lcom/agrilink/app/models/Tractor;", "imagePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "ownerName", "", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "selectedImageUri", "Landroid/net/Uri;", "tractorViewModel", "Lcom/agrilink/app/viewmodels/TractorViewModel;", "getTractorViewModel", "()Lcom/agrilink/app/viewmodels/TractorViewModel;", "tractorViewModel$delegate", "Lkotlin/Lazy;", "userViewModel", "Lcom/agrilink/app/viewmodels/UserViewModel;", "getUserViewModel", "()Lcom/agrilink/app/viewmodels/UserViewModel;", "userViewModel$delegate", "loadOwnerName", "", "observeViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openImagePicker", "populateFields", "tractor", "saveTractor", "setupClickListeners", "setupDropdowns", "setupToolbar", "validateInputs", "", "app_release"})
public final class AddEditTractorActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityAddEditTractorBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy tractorViewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy userViewModel$delegate = null;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    @org.jetbrains.annotations.Nullable()
    private com.agrilink.app.models.Tractor editingTractor;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri selectedImageUri;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String ownerName = "";
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> imagePickerLauncher = null;
    
    public AddEditTractorActivity() {
        super();
    }
    
    private final com.agrilink.app.viewmodels.TractorViewModel getTractorViewModel() {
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
    
    private final void setupDropdowns() {
    }
    
    /**
     * Loads the owner's name for embedding in the tractor record.
     */
    private final void loadOwnerName() {
    }
    
    /**
     * Pre-fills fields when editing an existing tractor.
     */
    private final void populateFields(com.agrilink.app.models.Tractor tractor) {
    }
    
    private final void setupClickListeners() {
    }
    
    private final void openImagePicker() {
    }
    
    /**
     * Builds the Tractor object and calls the appropriate save method.
     */
    private final void saveTractor() {
    }
    
    private final void observeViewModel() {
    }
    
    private final boolean validateInputs() {
        return false;
    }
}