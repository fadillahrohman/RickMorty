# Pertahankan semua class publik di dalam modul :core agar tidak dipangkas saat library di-minify
-keep class com.apps.rickmorty.core.** { *; }

# Pertahankan OkHttp & Retrofit secara utuh (mencegah ClassCastException di CoreModule)
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-keep class okio.** { *; }
-keep class retrofit2.** { *; }
-keep interface retrofit2.** { *; }
-keepattributes Signature, InnerClasses, EnclosingMethod
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# SQLCipher & Room
-keep class net.zetetic.** { *; }
-keep class net.sqlcipher.** { *; }
-keep class org.sqlite.** { *; }
-dontwarn net.zetetic.**
-dontwarn net.sqlcipher.**
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**