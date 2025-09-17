plugins {
    alias(libs.plugins.estanteapp.composeMultiplatform)
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.core.resources)
            api(libs.composeIcons.tablerIcons)
            implementation(libs.kotlinx.immutable)

            implementation(compose.components.uiToolingPreview)
        }
    }
}

dependencies {
    debugImplementation(libs.androidx.ui.tooling)
}