# =============================================================================
# Better Ancient Cities ProGuard configuration
# Shrink only. Names stay as they are, so error reports stay readable and no
# mapping file is needed. Mostly this drops the unused parts of the Kotlin
# standard library; the database drivers and other libraries are kept whole.
# =============================================================================
-dontobfuscate
-dontoptimize
-dontnote **

# The plugin itself is small and finds parts of itself by name (the adapters,
# the Dialog setup screens), so all of it is kept as written.
-keep class com.esmpfun.betterancientcities.** { *; }

# Bukkit finds event handlers by reflection.
-keepclassmembers class * implements org.bukkit.event.Listener {
    @org.bukkit.event.EventHandler <methods>;
}

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Libraries that find their own parts by reflection, ServiceLoader, JNI or field
# updaters. io.github.darkstarworks.acp holds the relocated HikariCP, PluginPulse
# and FastStats.
-keep class org.sqlite.** { *; }
-keep class com.mysql.** { *; }
-keep class io.github.darkstarworks.acp.** { *; }
-keep class com.google.gson.** { *; }
-keep class kotlinx.coroutines.** { *; }

-keepattributes Exceptions, InnerClasses, Signature, EnclosingMethod, *Annotation*, SourceFile, LineNumberTable, RuntimeVisible*Annotations, MethodParameters

# The server provides these, and the libraries above name optional parts we do not ship.
-dontwarn org.bukkit.**
-dontwarn io.papermc.**
-dontwarn com.destroystokyo.**
-dontwarn net.kyori.**
-dontwarn net.md_5.**
-dontwarn org.slf4j.**
-dontwarn com.mysql.**
-dontwarn org.sqlite.**
-dontwarn io.github.darkstarworks.acp.**
-dontwarn com.google.**
-dontwarn kotlinx.coroutines.**
-dontwarn org.jetbrains.annotations.**
-dontwarn org.jspecify.**
-dontwarn kotlin.**
-dontwarn javax.**
-dontwarn java.**
-dontwarn jdk.**
-dontwarn sun.**
-dontwarn org.apache.**
-dontwarn com.oracle.**
-dontwarn io.opentelemetry.**
