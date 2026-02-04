plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.momentum_sportsclubmanagement"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.momentum_sportsclubmanagement"
        minSdk = 23
        //noinspection OldTargetApi
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        vectorDrawables.useSupportLibrary = true

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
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

dependenciesInfo {
    includeInApk = false
    includeInBundle = false
}

// 🔥 Avoid AndroidX conflicts with AARs
buildFeatures {
    viewBinding = true
}
}

dependencies {


    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.activity:activity:1.9.2")
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")
    implementation ("com.airbnb.android:lottie:6.0.0")
    implementation ("com.google.android.material:material:1.12.0")
    implementation ("com.google.android.material:material:1.9.0")


    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    configurations.all {
        resolutionStrategy {
            force("androidx.core:core-ktx:1.12.0")
            force("androidx.appcompat:appcompat:1.6.1")
            force("com.google.android.material:material:1.12.0")
        }
    }
}