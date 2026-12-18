import java.io.FileInputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)

    id("kotlin-parcelize")
    id("kotlinx-serialization")
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")

    id("com.google.gms.google-services")
    alias(libs.plugins.kotlin.android)
}

val adsConfig = rootProject.file("adsconfig.properties")
val adsConfigProperties = Properties()
adsConfigProperties.load(FileInputStream(adsConfig))

android {
    namespace = "com.libads.monet.app"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }
    ndkVersion = "27.0.12077973"

    defaultConfig {
        applicationId = "com.libads.monet.app"
        minSdk = 26
        targetSdk = 36
        versionCode = 103
        versionName = "1.0.3"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        buildConfigField("String", "MONET_LICENSE_KEY", adsConfigProperties.getProperty("monet_license_key"))
        buildConfigField("String", "ADJUST_TOKEN", adsConfigProperties.getProperty("adjust_token", "\"\""))
        buildConfigField("String", "APPSFLYER_DEV_KEY", adsConfigProperties.getProperty("appsflyer_dev_key", "\"\""))
        buildConfigField("String", "TEST_DEVICE_IDS", adsConfigProperties.getProperty("test_device_ids", "\"\""))

        val formattedDate = SimpleDateFormat("MM.dd.yyyy", Locale.getDefault()).format(Date())
        base.archivesName = "LibsAdsMonet_v$versionName($versionCode)_$formattedDate"
    }

    val keystoreFile = rootProject.file("keystore.properties")
    if (keystoreFile.exists()) {
        val keystore = Properties().apply { load(FileInputStream(keystoreFile)) }
        signingConfigs {
            create("release") {
                storeFile = rootProject.file(keystore.getProperty("storeFile"))
                storePassword = keystore.getProperty("storePassword")
                keyAlias = keystore.getProperty("keyAlias")
                keyPassword = keystore.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        debug {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }

    flavorDimensions += listOf("default")

    productFlavors {
        create("develop") {
            buildConfigField("Long", "Minimum_Fetch", "5L")
            buildConfigField("Boolean", "build_debug", "true")

            manifestPlaceholders["ad_app_id"] = "ca-app-pub-3940256099942544~3347511713"
            buildConfigField("String", "aoa", adsConfigProperties.getProperty("aoa_debug"))
            buildConfigField("String", "aoa_splash", adsConfigProperties.getProperty("aoa_splash_debug"))
            buildConfigField("String", "int_splash", adsConfigProperties.getProperty("int_splash_debug"))
            buildConfigField("String", "int_inapp", adsConfigProperties.getProperty("int_inapp_debug"))
            buildConfigField("String", "nt_splash", adsConfigProperties.getProperty("nt_splash_debug"))
            buildConfigField("String", "nt_full_splash", adsConfigProperties.getProperty("nt_full_splash_debug"))
            buildConfigField("String", "nt_lang1", adsConfigProperties.getProperty("nt_lang1_debug"))
            buildConfigField("String", "nt_lang2", adsConfigProperties.getProperty("nt_lang2_debug"))
            buildConfigField("String", "nt_lang3", adsConfigProperties.getProperty("nt_lang3_debug"))
            buildConfigField("String", "nt_lang4", adsConfigProperties.getProperty("nt_lang4_debug"))
            buildConfigField("String", "nt_onb1", adsConfigProperties.getProperty("nt_onb1_debug"))
            buildConfigField("String", "nt_onb2", adsConfigProperties.getProperty("nt_onb2_debug"))
            buildConfigField("String", "nt_onb3", adsConfigProperties.getProperty("nt_onb3_debug"))
            buildConfigField("String", "nt_onb4", adsConfigProperties.getProperty("nt_onb4_debug"))
            buildConfigField("String", "nt_full_onb1", adsConfigProperties.getProperty("nt_full_onb1_debug"))
            buildConfigField("String", "nt_full_onb2", adsConfigProperties.getProperty("nt_full_onb2_debug"))
            buildConfigField("String", "nt_full_onb3", adsConfigProperties.getProperty("nt_full_onb3_debug"))
            buildConfigField("String", "nt_full_onb4", adsConfigProperties.getProperty("nt_full_onb4_debug"))
            buildConfigField("String", "nt_inapp", adsConfigProperties.getProperty("nt_inapp_debug"))
            buildConfigField("String", "nt_full_all", adsConfigProperties.getProperty("nt_full_all_debug"))
            buildConfigField("String", "bn_inapp", adsConfigProperties.getProperty("bn_inapp_debug"))
            buildConfigField("String", "rv_inapp", adsConfigProperties.getProperty("rv_inapp_debug"))
        }

        create("product") {
            buildConfigField("Long", "Minimum_Fetch", "3600L")
            buildConfigField("Boolean", "build_debug", "false")

            manifestPlaceholders["ad_app_id"] = "ca-app-pub-3607148519095421~9589200421"
            buildConfigField("String", "aoa", adsConfigProperties.getProperty("aoa"))
            buildConfigField("String", "aoa_splash", adsConfigProperties.getProperty("aoa_splash"))
            buildConfigField("String", "int_splash", adsConfigProperties.getProperty("int_splash"))
            buildConfigField("String", "int_inapp", adsConfigProperties.getProperty("int_inapp"))
            buildConfigField("String", "nt_splash", adsConfigProperties.getProperty("nt_splash"))
            buildConfigField("String", "nt_full_splash", adsConfigProperties.getProperty("nt_full_splash"))
            buildConfigField("String", "nt_lang1", adsConfigProperties.getProperty("nt_lang1"))
            buildConfigField("String", "nt_lang2", adsConfigProperties.getProperty("nt_lang2"))
            buildConfigField("String", "nt_lang3", adsConfigProperties.getProperty("nt_lang3"))
            buildConfigField("String", "nt_lang4", adsConfigProperties.getProperty("nt_lang4"))
            buildConfigField("String", "nt_onb1", adsConfigProperties.getProperty("nt_onb1"))
            buildConfigField("String", "nt_onb2", adsConfigProperties.getProperty("nt_onb2"))
            buildConfigField("String", "nt_onb3", adsConfigProperties.getProperty("nt_onb3"))
            buildConfigField("String", "nt_onb4", adsConfigProperties.getProperty("nt_onb4"))
            buildConfigField("String", "nt_full_onb1", adsConfigProperties.getProperty("nt_full_onb1"))
            buildConfigField("String", "nt_full_onb2", adsConfigProperties.getProperty("nt_full_onb2"))
            buildConfigField("String", "nt_full_onb3", adsConfigProperties.getProperty("nt_full_onb3"))
            buildConfigField("String", "nt_full_onb4", adsConfigProperties.getProperty("nt_full_onb4"))
            buildConfigField("String", "nt_inapp", adsConfigProperties.getProperty("nt_inapp"))
            buildConfigField("String", "nt_full_all", adsConfigProperties.getProperty("nt_full_all"))
            buildConfigField("String", "bn_inapp", adsConfigProperties.getProperty("bn_inapp"))
            buildConfigField("String", "rv_inapp", adsConfigProperties.getProperty("rv_inapp"))
        }
    }

    lintOptions {
        isAbortOnError = false
        isCheckAllWarnings = false
        isCheckReleaseBuilds = false
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    bundle {
        language {
            enableSplit = false
        }

        density {
            enableSplit = true
        }
        abi {
            enableSplit = true
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    implementation("com.google.dagger:hilt-android:2.57.1")
    ksp("com.google.dagger:hilt-android-compiler:2.57.1")
    implementation("androidx.hilt:hilt-lifecycle-viewmodel-compose:1.3.0")
    implementation("androidx.navigation:navigation-compose:2.9.7")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.10.0")
    implementation("com.google.code.gson:gson:2.13.2")
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")
    implementation("io.coil-kt.coil3:coil-compose:3.2.0")
    implementation("io.coil-kt.coil3:coil-network-okhttp:3.2.0")
    implementation("io.coil-kt.coil3:coil-video:3.2.0")
    implementation("androidx.paging:paging-runtime-ktx:3.3.6")
    implementation("androidx.paging:paging-compose:3.3.6")
    implementation(platform("com.google.firebase:firebase-bom:34.10.0"))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-config:23.0.1")
    implementation("com.airbnb.android:lottie-compose:6.7.1")
    implementation("androidx.media3:media3-exoplayer:1.9.2")
    implementation("androidx.media3:media3-ui:1.9.2")
    implementation("androidx.media3:media3-common:1.9.2")
    implementation("androidx.media3:media3-transformer:1.9.2")
    implementation("androidx.media3:media3-effect:1.9.2")
    implementation("com.google.android.play:review-ktx:2.0.2")
    implementation("com.google.android.play:app-update-ktx:2.1.0")
    implementation("com.android.billingclient:billing-ktx:9.0.0")
    implementation("androidx.hilt:hilt-work:1.3.0")
    ksp("androidx.hilt:hilt-compiler:1.3.0")

    implementation("com.libads.monet:monet-flow:${providers.gradleProperty("monet.version").get()}")
    implementation("com.facebook.android:facebook-android-sdk:18.1.3")
    implementation ("com.google.ads.mediation:facebook:6.20.0.2")
    implementation ("com.google.ads.mediation:mintegral:16.9.91.2")
    implementation ("com.google.ads.mediation:pangle:7.6.0.4.1")
    implementation ("com.google.ads.mediation:unity:4.16.3.0")
    implementation ("com.facebook.shimmer:shimmer:0.5.0")
    implementation("com.intuit.sdp:sdp-android:1.1.1")
    implementation("com.intuit.ssp:ssp-android:1.1.1")

    implementation("androidx.work:work-runtime-ktx:2.11.0")
}