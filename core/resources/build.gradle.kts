plugins {
    alias(libs.plugins.estanteapp.composeMultiplatform)
}

compose.resources {
    publicResClass = true
    packageOfResClass = "dev.igordesouza.resources"
    generateResClass = always
}