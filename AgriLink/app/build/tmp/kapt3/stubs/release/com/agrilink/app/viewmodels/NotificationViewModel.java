package com.agrilink.app.viewmodels;

/**
 * NotificationViewModel manages in-app notifications for all users.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00050\f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0018R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/agrilink/app/viewmodels/NotificationViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_sendState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/agrilink/app/utils/Resource;", "", "_unreadCount", "", "notificationRepository", "Lcom/agrilink/app/repositories/NotificationRepository;", "sendState", "Landroidx/lifecycle/LiveData;", "getSendState", "()Landroidx/lifecycle/LiveData;", "unreadCount", "getUnreadCount", "deleteNotification", "", "userId", "", "notificationId", "getUserNotifications", "", "Lcom/agrilink/app/models/Notification;", "loadUnreadCount", "markAllAsRead", "markAsRead", "sendNotification", "notification", "app_release"})
public final class NotificationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.agrilink.app.repositories.NotificationRepository notificationRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> _sendState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> sendState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> _unreadCount = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.lang.Integer> unreadCount = null;
    
    public NotificationViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.lang.Boolean>> getSendState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Integer> getUnreadCount() {
        return null;
    }
    
    /**
     * Returns a real-time LiveData stream of notifications for a user.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Notification>>> getUserNotifications(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    /**
     * Sends an in-app notification to a user.
     */
    public final void sendNotification(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Notification notification) {
    }
    
    /**
     * Marks a single notification as read.
     */
    public final void markAsRead(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationId) {
    }
    
    /**
     * Marks all notifications for the user as read.
     */
    public final void markAllAsRead(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
    }
    
    /**
     * Deletes a specific notification.
     */
    public final void deleteNotification(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationId) {
    }
    
    /**
     * Loads the unread notification count for badge display.
     */
    public final void loadUnreadCount(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
    }
}