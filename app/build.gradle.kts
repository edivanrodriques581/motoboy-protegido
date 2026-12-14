plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "br.com.motoboyprotegido"
    compileSdk = 35
    defaultConfig {
        applicationId = "br.com.motoboyprotegido"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1"
    }
}
