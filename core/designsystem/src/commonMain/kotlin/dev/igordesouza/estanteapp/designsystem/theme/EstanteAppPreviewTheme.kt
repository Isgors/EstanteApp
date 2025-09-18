package dev.igordesouza.estanteapp.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun EstanteAppPreviewTheme(
    isDarkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    EstanteAppTheme(isDarkTheme = isDarkTheme) {
        Column(modifier = Modifier.background(color = MaterialTheme.colorScheme.background)) {
            content()
        }
    }
}
