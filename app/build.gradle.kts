plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.blockmaster.game"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.blockmaster.game"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-native-preview"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":core"))
}
