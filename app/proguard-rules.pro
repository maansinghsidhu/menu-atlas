# MenuAtlas R8 Full Mode Proguard Keep Rules

# Kotlinx Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.northfield.menuatlas.**$$serializer { *; }
-keepclassmembers class com.northfield.menuatlas.** {
    *** Companion;
}
-keepclasseswithmembers class com.northfield.menuatlas.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Room Database
-keep class * extends androidx.room.RoomDatabase {
    <init>();
}
-keep @androidx.room.Entity class * { *; }
-dontwarn androidx.room.paging.**

# Google Play Billing v8
-keep class com.android.billingclient.api.** { *; }

# Credential Manager & Google Identity Services
-keep class androidx.credentials.** { *; }
-keep class com.google.android.libraries.identity.googleid.** { *; }

# Firebase Auth / Firestore / AI Logic
-keepattributes Signature
-keepattributes Exceptions
-keep class com.google.firebase.ai.** { *; }
-keep class com.google.firebase.auth.** { *; }
-keep class com.google.firebase.firestore.** { *; }

# Jetpack Glance Widgets
-keep class com.northfield.menuatlas.widget.** { *; }
