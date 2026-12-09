# ==============================================================================
# Quiz4Exam Production R8 / ProGuard Hardening Rules
# ==============================================================================

# Preserve annotations and generic signatures required by Room, Moshi, and Kotlin
-keepattributes RuntimeVisibleAnnotations,Signature,InnerClasses,EnclosingMethod

# 1. Room Database: Keep only RoomDatabase subclasses, @Entity tables, and @Dao interfaces
-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao interface * { *; }

# 2. Moshi JSON serialization (local bundled starter_quiz_seed.json & generated adapters)
-keepclassmembers class * {
    @com.squareup.moshi.Json <fields>;
}
-keep @com.squareup.moshi.JsonClass class * { *; }
-keep class * extends com.squareup.moshi.JsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
    public <init>(com.squareup.moshi.Moshi, java.lang.reflect.Type[]);
}
-keep class **JsonAdapter { *; }
-keep class kotlin.Metadata { *; }

# 3. Manifest-registered BroadcastReceiver for local daily streak reminders
-keep class in.bitware.quiz4exam.util.StreakReminderReceiver { *; }

# 4. Strip verbose, debug, info, and warning logging calls from production release builds
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
}
