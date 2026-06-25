package com.agrilink.app.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\t\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\n\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\f\u001a\u00020\r*\u00020\u000e\u001a\n\u0010\u000f\u001a\u00020\r*\u00020\u0001\u001a\n\u0010\u0010\u001a\u00020\r*\u00020\u0001\u001a\n\u0010\u0011\u001a\u00020\r*\u00020\u0001\u001a\u001e\u0010\u0012\u001a\u00020\u0006*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0015\u001a\n\u0010\u0016\u001a\u00020\u0006*\u00020\u0007\u001a\u001c\u0010\u0017\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a(\u0010\u001b\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d\u001a\n\u0010\u001e\u001a\u00020\u0001*\u00020\u001f\u001a\n\u0010 \u001a\u00020\u0001*\u00020\u001f\u001a\n\u0010!\u001a\u00020\u0001*\u00020\u001f\u001a\u0012\u0010\"\u001a\u00020\u0006*\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0001\u001a\n\u0010#\u001a\u00020\u0001*\u00020\u0013\u00a8\u0006$"}, d2 = {"capitalizeWords", "", "formatAcres", "", "formatCurrency", "hide", "", "Landroid/view/View;", "hideKeyboard", "Landroid/app/Activity;", "Landroidx/fragment/app/Fragment;", "invisible", "isNetworkAvailable", "", "Landroid/content/Context;", "isValidEmail", "isValidPassword", "isValidPhone", "onTextChanged", "Landroid/widget/EditText;", "action", "Lkotlin/Function1;", "show", "showSnackbar", "message", "duration", "", "showSnackbarAction", "actionText", "Lkotlin/Function0;", "toFormattedDate", "", "toFormattedDateTime", "toTimeAgo", "toast", "trimText", "app_release"})
public final class ExtensionsKt {
    
    /**
     * Extension functions used throughout the AgriLink application.
     */
    public static final void show(@org.jetbrains.annotations.NotNull()
    android.view.View $this$show) {
    }
    
    public static final void hide(@org.jetbrains.annotations.NotNull()
    android.view.View $this$hide) {
    }
    
    public static final void invisible(@org.jetbrains.annotations.NotNull()
    android.view.View $this$invisible) {
    }
    
    public static final void showSnackbar(@org.jetbrains.annotations.NotNull()
    android.view.View $this$showSnackbar, @org.jetbrains.annotations.NotNull()
    java.lang.String message, int duration) {
    }
    
    public static final void showSnackbarAction(@org.jetbrains.annotations.NotNull()
    android.view.View $this$showSnackbarAction, @org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String actionText, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> action) {
    }
    
    public static final void toast(@org.jetbrains.annotations.NotNull()
    android.content.Context $this$toast, @org.jetbrains.annotations.NotNull()
    java.lang.String message) {
    }
    
    public static final boolean isNetworkAvailable(@org.jetbrains.annotations.NotNull()
    android.content.Context $this$isNetworkAvailable) {
        return false;
    }
    
    public static final void hideKeyboard(@org.jetbrains.annotations.NotNull()
    android.app.Activity $this$hideKeyboard) {
    }
    
    public static final void hideKeyboard(@org.jetbrains.annotations.NotNull()
    androidx.fragment.app.Fragment $this$hideKeyboard) {
    }
    
    public static final void onTextChanged(@org.jetbrains.annotations.NotNull()
    android.widget.EditText $this$onTextChanged, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> action) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String trimText(@org.jetbrains.annotations.NotNull()
    android.widget.EditText $this$trimText) {
        return null;
    }
    
    public static final boolean isValidEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String $this$isValidEmail) {
        return false;
    }
    
    public static final boolean isValidPhone(@org.jetbrains.annotations.NotNull()
    java.lang.String $this$isValidPhone) {
        return false;
    }
    
    public static final boolean isValidPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String $this$isValidPassword) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String capitalizeWords(@org.jetbrains.annotations.NotNull()
    java.lang.String $this$capitalizeWords) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatCurrency(double $this$formatCurrency) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatAcres(double $this$formatAcres) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String toFormattedDate(long $this$toFormattedDate) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String toFormattedDateTime(long $this$toFormattedDateTime) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String toTimeAgo(long $this$toTimeAgo) {
        return null;
    }
}