
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "za.co.keepscottburghbeautiful"
    compileSdk = 35

    defaultConfig {
        applicationId = "za.co.keepscottburghbeautiful"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
