# Room & Generated _Impl classes
-keep class com.apps.rickmorty.core.data.source.local.room.** { *; }
-keep class com.apps.rickmorty.core.data.source.local.entity.** { *; }

# SQLCipher
-keep class net.zetetic.** { *; }
-keep class net.sqlcipher.** { *; }
-keep class org.sqlite.** { *; }
-dontwarn net.zetetic.**
-dontwarn net.sqlcipher.**

# Gson / Retrofit Models
-keep class com.apps.rickmorty.core.data.source.remote.response.** { *; }
-keep class com.apps.rickmorty.core.domain.model.** { *; }
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# Koin & ViewModels
-keep class * extends androidx.lifecycle.ViewModel { <init>(...); }
-keep class com.apps.rickmorty.di.** { *; }
-keep class com.apps.rickmorty.core.di.** { *; }
-keep class com.apps.rickmorty.favorite.** { *; }

# LeakCanary (agar tidak error saat debug di-minify)
-dontwarn leakcanary.**
-dontwarn shark.**
-keep class leakcanary.** { *; }

# OkHttp & Retrofit
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**