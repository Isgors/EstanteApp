package dev.igordesouza.estanteapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform