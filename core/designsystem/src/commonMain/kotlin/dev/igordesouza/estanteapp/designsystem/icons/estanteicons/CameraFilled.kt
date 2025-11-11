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
import kotlin.Unit

val EstanteIcons.Filled.Camera: ImageVector
    get() {
        if (cameraFilled != null) {
            return cameraFilled!!
        }
        cameraFilled = Builder(name = "cameraFilled", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 17.5f)
                    curveTo(13.25f, 17.5f, 14.313f, 17.063f, 15.188f, 16.188f)
                    curveTo(16.063f, 15.313f, 16.5f, 14.25f, 16.5f, 13.0f)
                    curveTo(16.5f, 11.75f, 16.063f, 10.687f, 15.188f, 9.812f)
                    curveTo(14.313f, 8.937f, 13.25f, 8.5f, 12.0f, 8.5f)
                    curveTo(10.75f, 8.5f, 9.687f, 8.937f, 8.812f, 9.812f)
                    curveTo(7.937f, 10.687f, 7.5f, 11.75f, 7.5f, 13.0f)
                    curveTo(7.5f, 14.25f, 7.937f, 15.313f, 8.812f, 16.188f)
                    curveTo(9.687f, 17.063f, 10.75f, 17.5f, 12.0f, 17.5f)
                    close()
                    moveTo(4.0f, 21.0f)
                    curveTo(3.45f, 21.0f, 2.979f, 20.804f, 2.588f, 20.413f)
                    curveTo(2.196f, 20.021f, 2.0f, 19.55f, 2.0f, 19.0f)
                    verticalLineTo(7.0f)
                    curveTo(2.0f, 6.45f, 2.196f, 5.979f, 2.588f, 5.588f)
                    curveTo(2.979f, 5.196f, 3.45f, 5.0f, 4.0f, 5.0f)
                    horizontalLineTo(7.15f)
                    lineTo(8.4f, 3.65f)
                    curveTo(8.583f, 3.433f, 8.804f, 3.271f, 9.062f, 3.162f)
                    curveTo(9.321f, 3.054f, 9.592f, 3.0f, 9.875f, 3.0f)
                    horizontalLineTo(14.125f)
                    curveTo(14.408f, 3.0f, 14.679f, 3.054f, 14.938f, 3.162f)
                    curveTo(15.196f, 3.271f, 15.417f, 3.433f, 15.6f, 3.65f)
                    lineTo(16.85f, 5.0f)
                    horizontalLineTo(20.0f)
                    curveTo(20.55f, 5.0f, 21.021f, 5.196f, 21.413f, 5.588f)
                    curveTo(21.804f, 5.979f, 22.0f, 6.45f, 22.0f, 7.0f)
                    verticalLineTo(19.0f)
                    curveTo(22.0f, 19.55f, 21.804f, 20.021f, 21.413f, 20.413f)
                    curveTo(21.021f, 20.804f, 20.55f, 21.0f, 20.0f, 21.0f)
                    horizontalLineTo(4.0f)
                    close()
                }
            }
        }
        .build()
        return cameraFilled!!
    }

private var cameraFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Filled.Camera, contentDescription = "")
    }
}
