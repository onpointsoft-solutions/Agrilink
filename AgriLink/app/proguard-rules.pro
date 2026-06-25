# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# Keep Firebase model classes (they use reflection)
-keep class com.agrilink.app.models.** { *; }

# Keep Firebase Auth
-keep class com.google.firebase.auth.** { *; }

# Keep Firebase Database
-keep class com.google.firebase.database.** { *; }
-keepclassmembers class com.agrilink.app.models.** {
    public <init>();
    public <fields>;
}

# Keep Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
 <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}

# Keep FCM
-keep class com.google.firebase.messaging.** { *; }

# Keep Navigation Component
-keep class androidx.navigation.** { *; }

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}
