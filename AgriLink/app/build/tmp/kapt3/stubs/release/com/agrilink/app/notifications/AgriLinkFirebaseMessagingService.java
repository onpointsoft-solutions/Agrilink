package com.agrilink.app.notifications;

/**
 * Firebase Cloud Messaging service for handling push notifications.
 * Receives messages and displays them as system notifications.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/agrilink/app/notifications/AgriLinkFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "()V", "onMessageReceived", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "", "showNotification", "title", "body", "bookingId", "app_release"})
public final class AgriLinkFirebaseMessagingService extends com.google.firebase.messaging.FirebaseMessagingService {
    
    public AgriLinkFirebaseMessagingService() {
        super();
    }
    
    /**
     * Called when a new FCM token is generated (on first run or token refresh).
     * Saves the new token to Firebase under the current user's profile.
     */
    @java.lang.Override()
    public void onNewToken(@org.jetbrains.annotations.NotNull()
    java.lang.String token) {
    }
    
    /**
     * Called when a push notification is received while the app is in the foreground.
     * Builds and displays the notification.
     */
    @java.lang.Override()
    public void onMessageReceived(@org.jetbrains.annotations.NotNull()
    com.google.firebase.messaging.RemoteMessage remoteMessage) {
    }
    
    /**
     * Builds and displays a system notification using NotificationCompat.
     */
    private final void showNotification(java.lang.String title, java.lang.String body, java.lang.String bookingId) {
    }
}