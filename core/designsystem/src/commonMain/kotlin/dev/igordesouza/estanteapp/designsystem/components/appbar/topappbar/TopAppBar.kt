package dev.igordesouza.estanteapp.designsystem.components.appbar.topappbar

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.igordesouza.estanteapp.designsystem.icons.EstanteIcons
import dev.igordesouza.estanteapp.designsystem.icons.estanteicons.Book
import dev.igordesouza.estanteapp.designsystem.theme.EstanteAppPreviewTheme

import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstanteTopAppBar(
    modifier: Modifier = Modifier,
    isTitleIconVisible: Boolean = true,
    leftAction: @Composable (() -> Unit)? = null,
    onNavigationClick: (() -> Unit)? = null,
    onSearchClick: (() -> Unit)? = null,
    onMoreClick: (() -> Unit)? = null
) {
    val isDarkTheme = isSystemInDarkTheme()

    val titleIcon = if (isDarkTheme) {
        EstanteIcons.Outlined.Book
    } else {
        EstanteIcons.Filled.Book
    }

    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            if(isTitleIconVisible) {
                Icon(
                    imageVector = titleIcon,
                    contentDescription = null
                )
            }
        },
        navigationIcon = {
            if(onNavigationClick != null){
                IconButton(onClick = onNavigationClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                }
            } else {
                leftAction?.invoke()
            }
        },
        actions = {
            if(onSearchClick != null) {
                IconButton(onClick = onSearchClick) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null
                    )
                }
            }
            if(onMoreClick != null) {
                IconButton(onClick = onMoreClick) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = null
                    )
                }
            }
        }
    )
}


@Preview
@Composable
private fun EstanteTopAppBarPreviewLight() {
    EstanteAppPreviewTheme(isDarkTheme = false) {
        EstanteTopAppBar(
            onNavigationClick = {},
            onSearchClick = {},
            onMoreClick = {}
        )
    }
}

@Preview
@Composable
private fun EstanteTopAppBarPreviewDark() {
    EstanteAppPreviewTheme(isDarkTheme = true) {
        EstanteTopAppBar(
            onNavigationClick = {},
            onSearchClick = {},
            onMoreClick = {}
        )
    }
}