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

val EstanteIcons.Outlined.Rocket: ImageVector
    get() {
        if (rocketOutlined != null) {
            return rocketOutlined!!
        }
        rocketOutlined = Builder(name = "rocketOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF44474E)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(14.13f, 22.19f)
                    lineTo(12.5f, 18.36f)
                    curveTo(14.07f, 17.78f, 15.54f, 17.0f, 16.9f, 16.09f)
                    lineTo(14.13f, 22.19f)
                    close()
                    moveTo(6.64f, 12.5f)
                    lineTo(2.81f, 10.87f)
                    lineTo(8.91f, 8.1f)
                    curveTo(8.0f, 9.46f, 7.22f, 10.93f, 6.64f, 12.5f)
                    close()
                    moveTo(20.22f, 4.0f)
                    curveTo(20.5f, 4.0f, 20.75f, 4.0f, 20.96f, 4.05f)
                    curveTo(21.13f, 5.44f, 20.94f, 8.3f, 17.66f, 11.58f)
                    curveTo(15.96f, 13.29f, 13.93f, 14.6f, 11.65f, 15.47f)
                    lineTo(9.5f, 13.37f)
                    curveTo(10.42f, 11.06f, 11.73f, 9.03f, 13.42f, 7.34f)
                    curveTo(16.18f, 4.58f, 18.64f, 4.0f, 20.22f, 4.0f)
                    close()
                    moveTo(20.22f, 2.0f)
                    curveTo(18.24f, 2.0f, 15.24f, 2.69f, 12.0f, 5.93f)
                    curveTo(9.81f, 8.12f, 8.5f, 10.53f, 7.65f, 12.64f)
                    curveTo(7.37f, 13.39f, 7.56f, 14.21f, 8.11f, 14.77f)
                    lineTo(10.24f, 16.89f)
                    curveTo(10.62f, 17.27f, 11.13f, 17.5f, 11.66f, 17.5f)
                    curveTo(11.89f, 17.5f, 12.13f, 17.44f, 12.36f, 17.35f)
                    curveTo(14.5f, 16.53f, 16.88f, 15.19f, 19.07f, 13.0f)
                    curveTo(24.73f, 7.34f, 22.61f, 2.39f, 22.61f, 2.39f)
                    curveTo(22.61f, 2.39f, 21.7f, 2.0f, 20.22f, 2.0f)
                    close()
                    moveTo(15.54f, 9.46f)
                    curveTo(14.76f, 8.68f, 14.76f, 7.41f, 15.54f, 6.63f)
                    curveTo(16.32f, 5.85f, 17.59f, 5.85f, 18.37f, 6.63f)
                    curveTo(19.14f, 7.41f, 19.15f, 8.68f, 18.37f, 9.46f)
                    curveTo(17.59f, 10.24f, 16.32f, 10.24f, 15.54f, 9.46f)
                    close()
                    moveTo(7.24f, 22.0f)
                    lineTo(10.88f, 18.36f)
                    curveTo(10.54f, 18.27f, 10.21f, 18.12f, 9.91f, 17.91f)
                    lineTo(5.83f, 22.0f)
                    horizontalLineTo(7.24f)
                    close()
                    moveTo(3.0f, 22.0f)
                    horizontalLineTo(4.41f)
                    lineTo(9.18f, 17.24f)
                    lineTo(7.76f, 15.83f)
                    lineTo(3.0f, 20.59f)
                    verticalLineTo(22.0f)
                    close()
                    moveTo(3.0f, 19.17f)
                    lineTo(7.09f, 15.09f)
                    curveTo(6.88f, 14.79f, 6.73f, 14.47f, 6.64f, 14.12f)
                    lineTo(3.0f, 17.76f)
                    verticalLineTo(19.17f)
                    close()
                }
            }
        }
        .build()
        return rocketOutlined!!
    }

private var rocketOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Rocket, contentDescription = "")
    }
}
