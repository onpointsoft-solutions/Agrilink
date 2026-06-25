package com.agrilink.app.utils;

/**
 * App-wide constants used throughout AgriLink.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u000e\u0010*\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007\u00a8\u00060"}, d2 = {"Lcom/agrilink/app/utils/Constants;", "", "()V", "COUNTIES", "", "", "getCOUNTIES", "()Ljava/util/List;", "DB_BOOKINGS", "DB_CHATS", "DB_CHAT_ROOMS", "DB_FARMERS", "DB_FAVORITES", "DB_NOTIFICATIONS", "DB_OWNERS", "DB_REVIEWS", "DB_SETTINGS", "DB_TRACTORS", "DB_USERS", "EXTRA_BOOKING", "EXTRA_BOOKING_ID", "EXTRA_CHAT_ID", "EXTRA_OWNER_ID", "EXTRA_TRACTOR", "EXTRA_TRACTOR_ID", "EXTRA_USER_ID", "NOTIFICATION_CHANNEL_ID", "NOTIFICATION_CHANNEL_NAME", "PREF_FCM_TOKEN", "PREF_NAME", "PREF_ONBOARDING_DONE", "PREF_USER_ID", "PREF_USER_ROLE", "REQUEST_CAMERA", "", "REQUEST_IMAGE_PICK", "REQUEST_LOCATION_PERMISSION", "ROLE_ADMIN", "ROLE_FARMER", "ROLE_OWNER", "SERVICE_TYPES", "getSERVICE_TYPES", "STORAGE_CHAT_IMAGES", "STORAGE_DOCUMENTS", "STORAGE_PROFILE_IMAGES", "STORAGE_TRACTOR_IMAGES", "TRACTOR_TYPES", "getTRACTOR_TYPES", "app_release"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_USERS = "Users";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_FARMERS = "Farmers";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_OWNERS = "Owners";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_TRACTORS = "Tractors";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_BOOKINGS = "Bookings";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_NOTIFICATIONS = "Notifications";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_REVIEWS = "Reviews";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_CHATS = "Chats";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_CHAT_ROOMS = "ChatRooms";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_SETTINGS = "Settings";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DB_FAVORITES = "Favorites";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STORAGE_PROFILE_IMAGES = "profile_images";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STORAGE_TRACTOR_IMAGES = "tractor_images";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STORAGE_DOCUMENTS = "documents";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String STORAGE_CHAT_IMAGES = "chat_images";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_FARMER = "farmer";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_OWNER = "owner";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ROLE_ADMIN = "admin";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_NAME = "agrilink_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_USER_ID = "user_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_USER_ROLE = "user_role";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_ONBOARDING_DONE = "onboarding_done";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_FCM_TOKEN = "fcm_token";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_TRACTOR_ID = "tractor_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_BOOKING_ID = "booking_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_USER_ID = "user_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CHAT_ID = "chat_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_OWNER_ID = "owner_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_TRACTOR = "tractor";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_BOOKING = "booking";
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> SERVICE_TYPES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> COUNTIES = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<java.lang.String> TRACTOR_TYPES = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String NOTIFICATION_CHANNEL_ID = "agrilink_notifications";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String NOTIFICATION_CHANNEL_NAME = "AgriLink Notifications";
    public static final int REQUEST_IMAGE_PICK = 1001;
    public static final int REQUEST_CAMERA = 1002;
    public static final int REQUEST_LOCATION_PERMISSION = 1003;
    @org.jetbrains.annotations.NotNull()
    public static final com.agrilink.app.utils.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getSERVICE_TYPES() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getCOUNTIES() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getTRACTOR_TYPES() {
        return null;
    }
}