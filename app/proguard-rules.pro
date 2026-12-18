-keepnames enum com.libads.monet.app.** { *; }
-keepclassmembers enum com.libads.monet.app.** {
    <fields>;
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
-keepnames class * extends com.libads.monet.app.common.ads.common.adplacement.PlacementAd
-keep class com.libads.monet.app.common.tracking.** { *; }
