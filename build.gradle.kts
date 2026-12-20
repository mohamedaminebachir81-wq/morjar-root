plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.morjar.dfrootdiagnostic"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.morjar.dfrootdiagnostic"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        versionName = "4.8.1-diagnostic"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
