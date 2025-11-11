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

val EstanteIcons.Outlined.Home: ImageVector
    get() {
        if (homeOutlined != null) {
            return homeOutlined!!
        }
        homeOutlined = Builder(name = "homeOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(6.0f, 19.0f)
                    horizontalLineTo(9.0f)
                    verticalLineTo(13.0f)
                    horizontalLineTo(15.0f)
                    verticalLineTo(19.0f)
                    horizontalLineTo(18.0f)
                    verticalLineTo(10.0f)
                    lineTo(12.0f, 5.5f)
                    lineTo(6.0f, 10.0f)
                    verticalLineTo(19.0f)
                    close()
                    moveTo(6.0f, 21.0f)
                    curveTo(5.45f, 21.0f, 4.979f, 20.804f, 4.588f, 20.413f)
                    curveTo(4.196f, 20.021f, 4.0f, 19.55f, 4.0f, 19.0f)
                    verticalLineTo(10.0f)
                    curveTo(4.0f, 9.683f, 4.071f, 9.383f, 4.213f, 9.1f)
                    curveTo(4.354f, 8.817f, 4.55f, 8.583f, 4.8f, 8.4f)
                    lineTo(10.8f, 3.9f)
                    curveTo(10.983f, 3.767f, 11.175f, 3.667f, 11.375f, 3.6f)
                    curveTo(11.575f, 3.533f, 11.783f, 3.5f, 12.0f, 3.5f)
                    curveTo(12.217f, 3.5f, 12.425f, 3.533f, 12.625f, 3.6f)
                    curveTo(12.825f, 3.667f, 13.017f, 3.767f, 13.2f, 3.9f)
                    lineTo(19.2f, 8.4f)
                    curveTo(19.45f, 8.583f, 19.646f, 8.817f, 19.788f, 9.1f)
                    curveTo(19.929f, 9.383f, 20.0f, 9.683f, 20.0f, 10.0f)
                    verticalLineTo(19.0f)
                    curveTo(20.0f, 19.55f, 19.804f, 20.021f, 19.413f, 20.413f)
                    curveTo(19.021f, 20.804f, 18.55f, 21.0f, 18.0f, 21.0f)
                    horizontalLineTo(13.0f)
                    verticalLineTo(15.0f)
                    horizontalLineTo(11.0f)
                    verticalLineTo(21.0f)
                    horizontalLineTo(6.0f)
                    close()
                }
            }
        }
        .build()
        return homeOutlined!!
    }

private var homeOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Home, contentDescription = "")
    }
}
