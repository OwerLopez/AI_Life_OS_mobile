# ── AI Life OS ProGuard / R8 rules ─────────────────────────────────────────────

# Keep domain models (used with reflection by Firestore + serialization).
-keep class com.ailifeos.domain.model.** { *; }

# kotlinx.serialization — keep generated serializers.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**
-keepclassmembers class **$$serializer { *; }
-keepclasseswithmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.ailifeos.**$$serializer { *; }
-keepclassmembers class com.ailifeos.core.network.gemini.model.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}

# Retrofit / OkHttp.
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**
-keepattributes Signature, Exceptions
-keepclasseswithmembers,allowshrinking class retrofit2.Call

# Firebase.
-keep class com.google.firebase.** { *; }
-dontwarn com.google.firebase.**

# Coroutines.
-keepclassmembers class kotlinx.coroutines.** { volatile <fields>; }

# Hilt generates code; nothing extra required, but keep entry points.
-keep class dagger.hilt.** { *; }
