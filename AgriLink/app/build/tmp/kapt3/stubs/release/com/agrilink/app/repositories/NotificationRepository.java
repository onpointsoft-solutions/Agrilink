package com.agrilink.app.repositories;

/**
 * NotificationRepository manages in-app notifications stored in Firebase.
 * Notifications are written here; FCM handles push delivery separately.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00060\u00102\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0016\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/agrilink/app/repositories/NotificationRepository;", "", "()V", "database", "Lcom/google/firebase/database/DatabaseReference;", "deleteNotification", "Lcom/agrilink/app/utils/Resource;", "", "userId", "", "notificationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnreadCount", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserNotifications", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/agrilink/app/models/Notification;", "markAllAsRead", "markAsRead", "sendNotification", "notification", "(Lcom/agrilink/app/models/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class NotificationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.database.DatabaseReference database = null;
    
    public NotificationRepository() {
        super();
    }
    
    /**
     * Creates a new notification for a user in the database.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object sendNotification(@org.jetbrains.annotations.NotNull()
    com.agrilink.app.models.Notification notification, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Real-time listener for a user's notifications.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.agrilink.app.utils.Resource<java.util.List<com.agrilink.app.models.Notification>>> getUserNotifications(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    /**
     * Marks a single notification as read.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markAsRead(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Marks all notifications for a user as read.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markAllAsRead(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Deletes a specific notification.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteNotification(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String notificationId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.agrilink.app.utils.Resource<java.lang.Boolean>> $completion) {
        return null;
    }
    
    /**
     * Gets the count of unread notifications for a user.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUnreadCount(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
}