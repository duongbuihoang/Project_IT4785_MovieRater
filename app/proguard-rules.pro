# Proguard rules for MovieRater

# Retrofit & Gson
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn sun.misc.**
-keep class com.google.gson.** { *; }
-keep class com.movieRater.app.data.remote.dto.** { *; }
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Room
-keep class androidx.room.** { *; }
-dontwarn androidx.room.paging.**
-keep class com.movieRater.app.data.local.entity.** { *; }

# Coil
-dontwarn coil.**
