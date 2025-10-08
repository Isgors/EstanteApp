package dev.igordesouza.estanteapp.designsystem.components.appbar.searchbar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import dev.igordesouza.estanteapp.designsystem.theme.EstanteAppPreviewTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

/**
 * A dedicated search bar composable with slots for leading and trailing icons.
 *
 * This composable acts as a customizable search input field.
 * - The `leadingIcon` serves as the "left component".
 * - The `TextField` itself is the "center search component".
 * - The `trailingIcon` serves as the "right component".
 *
 * @param query The current search query text to be displayed.
 * @param onQueryChange Callback invoked when the search query text changes.
 * @param onSearch Callback invoked when the user triggers a search action from the keyboard.
 * @param placeholder The placeholder text to display when the query is empty.
 * @param modifier The modifier to be applied to the search bar.
 * @param leadingIcon The composable to display at the start of the search bar (left component).
 * Typically a navigation or search icon.
 * @param trailingIcon The composable to display at the end of the search bar (right component).
 * Typically a button to clear the search query.
 * @param keyboardOptions Software keyboard options that instruct the keyboard on how to behave.
 * @param keyboardActions Actions to be triggered in response to IME events from the keyboard.
 */
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit = {},
    onSearch: (String) -> Unit = {},
    onDismiss: (Boolean) -> Unit = {},
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
    keyboardActions: KeyboardActions = KeyboardActions(onSearch = { onSearch(query) }),
) {
    TextField(
        shape = CircleShape,
        modifier = modifier.fillMaxWidth(),
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text(text = placeholder) },
        leadingIcon = {
            IconButton(onClick = { onDismiss.invoke(true) }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Navigate Back"
                )
            }
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange.invoke("") }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear Search"
                    )
                }
            }
        },
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            unfocusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            disabledContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            focusedIndicatorColor = Color.Transparent, // No underline when focused
            unfocusedIndicatorColor = Color.Transparent, // No underline when unfocused
            disabledIndicatorColor = Color.Transparent, // No underline when disabled
        )
    )
}

@Preview()
@Composable
private fun SearchBarPreviewEmpty() {
    var query by remember { mutableStateOf("") }
    EstanteAppPreviewTheme {
        SearchBar(
            query = query,
            onQueryChange = { query = it },
            onSearch = { println("Search triggered for: $it") },
            placeholder = "Search your library...",
        )
    }
}

@Preview
@Composable
private fun SearchBarPreviewWithQuery() {
    var query by remember { mutableStateOf("The Lord of the Rings") }
    EstanteAppPreviewTheme(
        isDarkTheme = true
    ) {
        SearchBar(
            query = query,
            onQueryChange = { query = it },
            onSearch = { println("Search triggered for: $it") },
            placeholder = "Search your library..."
        )
    }
}
