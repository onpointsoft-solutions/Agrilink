package com.agrilink.app.activities;

/**
 * OnboardingActivity shows a 3-page introduction to AgriLink.
 * Users can swipe through pages or skip directly to Login.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/agrilink/app/activities/OnboardingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/agrilink/app/databinding/ActivityOnboardingBinding;", "onboardingItems", "", "Lcom/agrilink/app/models/OnboardingItem;", "prefManager", "Lcom/agrilink/app/utils/PreferenceManager;", "finishOnboarding", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupClickListeners", "setupViewPager", "updateButtonState", "position", "", "app_release"})
public final class OnboardingActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.agrilink.app.databinding.ActivityOnboardingBinding binding;
    private com.agrilink.app.utils.PreferenceManager prefManager;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.agrilink.app.models.OnboardingItem> onboardingItems = null;
    
    public OnboardingActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    /**
     * Sets up the ViewPager2 with onboarding pages and tab indicators.
     */
    private final void setupViewPager() {
    }
    
    /**
     * Updates the Next/Get Started button based on current page.
     */
    private final void updateButtonState(int position) {
    }
    
    /**
     * Sets up click listeners for Next and Skip buttons.
     */
    private final void setupClickListeners() {
    }
    
    /**
     * Marks onboarding as done and navigates to Login.
     */
    private final void finishOnboarding() {
    }
}