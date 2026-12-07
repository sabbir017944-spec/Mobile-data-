plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.sabbir.mobiledataswitch"
    compileSdk = 35

    defaultConfig {
        // New unique package ID to avoid any package/signature conflict with earlier test builds.
        applicationId = "com.sabbir017944.mobiledataswitch"
        minSdk = 23
        targetSdk = 32
        versionCode = 2
        versionName = "1.1"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
