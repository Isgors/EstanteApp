@file:Suppress("UnstableApiUsage")
import extension.getAndroidVersionCode
import extension.getVersionName

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.estanteapp.codeAnalysis)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.aboutLibraries)
}

android {
    namespace = "dev.igordesouza.estanteapp.android"

    defaultConfig.targetSdk = libs.versions.android.targetSdk.get().toInt()
    defaultConfig {
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        versionName = getVersionName()
        versionCode = getAndroidVersionCode()
    }

    buildFeatures {
        compose = true
    }

    packaging {
        resources.excludes.apply {
            add("META-INF/AL2.0")
            add("META-INF/LGPL2.1")
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(projects.shared)

    implementation(libs.splashscreen)
    implementation(libs.androidx.activity.compose)
    implementation(libs.koin.compose)
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    implementation(libs.compose.runtime)
}

