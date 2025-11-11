package dev.igordesouza.estanteapp.designsystem.icons.estanteicons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType.Companion.NonZero
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap.Companion.Butt
import androidx.compose.ui.graphics.StrokeJoin.Companion.Miter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.ImageVector.Builder
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.igordesouza.estanteapp.designsystem.icons.EstanteIcons

public val EstanteIcons.Filled.Media: ImageVector
    get() {
        if (mediaFilled != null) {
            return mediaFilled!!
        }
        mediaFilled = Builder(name = "mediaFilled", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(7.0f, 17.0f)
                    horizontalLineTo(17.0f)
                    curveTo(17.2f, 17.0f, 17.35f, 16.908f, 17.45f, 16.725f)
                    curveTo(17.55f, 16.542f, 17.533f, 16.367f, 17.4f, 16.2f)
                    lineTo(14.65f, 12.525f)
                    curveTo(14.55f, 12.392f, 14.417f, 12.325f, 14.25f, 12.325f)
                    curveTo(14.083f, 12.325f, 13.95f, 12.392f, 13.85f, 12.525f)
                    lineTo(11.25f, 16.0f)
                    lineTo(9.4f, 13.525f)
                    curveTo(9.3f, 13.392f, 9.167f, 13.325f, 9.0f, 13.325f)
                    curveTo(8.833f, 13.325f, 8.7f, 13.392f, 8.6f, 13.525f)
                    lineTo(6.6f, 16.2f)
                    curveTo(6.467f, 16.367f, 6.45f, 16.542f, 6.55f, 16.725f)
                    curveTo(6.65f, 16.908f, 6.8f, 17.0f, 7.0f, 17.0f)
                    close()
                    moveTo(5.0f, 21.0f)
                    curveTo(4.45f, 21.0f, 3.979f, 20.804f, 3.587f, 20.413f)
                    curveTo(3.196f, 20.021f, 3.0f, 19.55f, 3.0f, 19.0f)
                    verticalLineTo(5.0f)
                    curveTo(3.0f, 4.45f, 3.196f, 3.979f, 3.587f, 3.587f)
                    curveTo(3.979f, 3.196f, 4.45f, 3.0f, 5.0f, 3.0f)
                    horizontalLineTo(19.0f)
                    curveTo(19.55f, 3.0f, 20.021f, 3.196f, 20.413f, 3.587f)
                    curveTo(20.804f, 3.979f, 21.0f, 4.45f, 21.0f, 5.0f)
                    verticalLineTo(19.0f)
                    curveTo(21.0f, 19.55f, 20.804f, 20.021f, 20.413f, 20.413f)
                    curveTo(20.021f, 20.804f, 19.55f, 21.0f, 19.0f, 21.0f)
                    horizontalLineTo(5.0f)
                    close()
                }
            }
        }
        .build()
        return mediaFilled!!
    }

private var mediaFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Filled.Media, contentDescription = "")
    }
}
