plugins {
    alias(libs.plugins.estanteapp.multiplatform)
}
kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
        }
    }
}