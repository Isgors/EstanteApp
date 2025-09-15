package dev.igordesouza.estanteapp.date

import kotlinx.datetime.LocalDateTime

expect fun LocalDateTime.format(format: String): String
