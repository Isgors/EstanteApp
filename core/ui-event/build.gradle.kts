plugins {
    alias(libs.plugins.estanteapp.multiplatform)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            implementation(projects.core.coroutines)

            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
        }
    }
}