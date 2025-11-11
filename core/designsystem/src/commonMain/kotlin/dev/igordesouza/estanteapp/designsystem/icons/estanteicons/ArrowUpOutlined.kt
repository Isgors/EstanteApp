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

val EstanteIcons.Outlined.ArrowUp: ImageVector
    get() {
        if (arrowUpOutlined != null) {
            return arrowUpOutlined!!
        }
        arrowUpOutlined = Builder(name = "arrowUpOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF1C1B1F)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 22.0f)
                    curveTo(11.717f, 22.0f, 11.479f, 21.904f, 11.288f, 21.712f)
                    curveTo(11.096f, 21.521f, 11.0f, 21.283f, 11.0f, 21.0f)
                    verticalLineTo(5.825f)
                    lineTo(7.1f, 9.7f)
                    curveTo(6.916f, 9.883f, 6.687f, 9.979f, 6.412f, 9.988f)
                    curveTo(6.137f, 9.996f, 5.9f, 9.9f, 5.7f, 9.7f)
                    curveTo(5.516f, 9.517f, 5.425f, 9.283f, 5.425f, 9.0f)
                    curveTo(5.425f, 8.717f, 5.516f, 8.483f, 5.7f, 8.3f)
                    lineTo(11.3f, 2.7f)
                    curveTo(11.4f, 2.6f, 11.508f, 2.529f, 11.625f, 2.487f)
                    curveTo(11.741f, 2.446f, 11.866f, 2.425f, 12.0f, 2.425f)
                    curveTo(12.133f, 2.425f, 12.258f, 2.446f, 12.375f, 2.487f)
                    curveTo(12.491f, 2.529f, 12.6f, 2.6f, 12.7f, 2.7f)
                    lineTo(18.3f, 8.3f)
                    curveTo(18.483f, 8.483f, 18.575f, 8.712f, 18.575f, 8.987f)
                    curveTo(18.575f, 9.262f, 18.483f, 9.5f, 18.3f, 9.7f)
                    curveTo(18.1f, 9.9f, 17.862f, 10.0f, 17.587f, 10.0f)
                    curveTo(17.312f, 10.0f, 17.075f, 9.9f, 16.875f, 9.7f)
                    lineTo(13.0f, 5.825f)
                    verticalLineTo(21.0f)
                    curveTo(13.0f, 21.283f, 12.904f, 21.521f, 12.713f, 21.712f)
                    curveTo(12.521f, 21.904f, 12.283f, 22.0f, 12.0f, 22.0f)
                    close()
                }
            }
        }
        .build()
        return arrowUpOutlined!!
    }

private var arrowUpOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.ArrowUp, contentDescription = "")
    }
}
