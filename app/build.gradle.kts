plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.example.cyberagent"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.example.cyberagent"
        minSdk = 26
        targetSdk = 35
        versionCode = 3
        versionName = "1.1"
    }
}
