package dev.igordesouza.estanteapp.designsystem.components.chip

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.igordesouza.estanteapp.designsystem.theme.EstanteAppPreviewTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun DropdownChip(
    options: List<String>,
    modifier: Modifier = Modifier,
    initialSelection: String = options.firstOrNull() ?: "",
    enabled: Boolean = options.isNotEmpty(),
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(initialSelection) }

    val availableOptions = options.filter { it != selectedOption }

    Box(modifier = modifier) {
        FilterChip(
            selected = true,
            onClick = { if (enabled) expanded = !expanded },
            label = {
                Text(
                    selectedOption.ifEmpty { "Nenhuma opção" },
                    fontSize = 16.sp
                )
            },
            trailingIcon = {
                if (enabled && availableOptions.isNotEmpty()) {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null
                    )
                }
            },
            modifier = Modifier.height(36.dp),
            shape = RoundedCornerShape(50),
            enabled = enabled
        )

        if (enabled && availableOptions.isNotEmpty()) {
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                availableOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            selectedOption = option
                            expanded = false
                            onOptionSelected(option)
                        }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewDropdownChipEnabled() {
    EstanteAppPreviewTheme {
        DropdownChip(
            options = listOf("Para você", "Lançamentos", "Drama"),
            modifier = Modifier.padding(16.dp),
            onOptionSelected = { selected ->
                println("User selected: $selected")
            }
        )
    }
}

@Preview
@Composable
fun PreviewDropdownChipDisabled() {
    EstanteAppPreviewTheme {
        DropdownChip(
            options = emptyList(),
            modifier = Modifier.padding(16.dp),
            onOptionSelected = {}
        )
    }
}

