-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**
-keepclassmembers class kotlinx.serialization.json.** { *; }
-keep,includedescriptorclasses class com.zeyad.zfoot27.data.**$$serializer { *; }
-keepclassmembers class com.zeyad.zfoot27.data.** {
    *** Companion;
}
