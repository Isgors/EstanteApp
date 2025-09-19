@file:Suppress("UnstableApiUsage")

rootProject.name = "EstanteApp"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    includeBuild("build-logic")
    repositories {
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}

include(":androidApp")
include(":shared")
include(":desktopApp")
include(":core:navigation")
include(":core:coroutines")
include(":core:date")
include(":core:resources")
include(":core:designsystem")
include(":core:ui-event")
