plugins {
    alias(libs.plugins.estanteapp.multiplatform)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    explicitApi()
    sourceSets {
        commonMain.dependencies {
            implementation(libs.koin.core)
            implementation(projects.core.coroutines)
            implementation(libs.compose.navigation)
            implementation(libs.kotlinx.serialization.json)
        }
    }
}