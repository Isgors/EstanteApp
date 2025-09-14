package dev.igordesouza.estanteapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.igordesouza.estanteapp.shared.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "EstanteApp",
    ) {
        App()
    }
}