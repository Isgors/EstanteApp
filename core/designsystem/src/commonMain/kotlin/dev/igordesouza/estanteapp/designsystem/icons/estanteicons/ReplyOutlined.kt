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

val EstanteIcons.Outlined.Reply: ImageVector
    get() {
        if (replyOutlined != null) {
            return replyOutlined!!
        }
        replyOutlined = Builder(name = "replyOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(20.0f, 19.0f)
                    curveTo(19.716f, 19.0f, 19.479f, 18.904f, 19.288f, 18.712f)
                    curveTo(19.096f, 18.521f, 19.0f, 18.283f, 19.0f, 18.0f)
                    verticalLineTo(15.0f)
                    curveTo(19.0f, 14.167f, 18.708f, 13.458f, 18.125f, 12.875f)
                    curveTo(17.542f, 12.292f, 16.833f, 12.0f, 16.0f, 12.0f)
                    horizontalLineTo(6.8f)
                    lineTo(9.725f, 14.925f)
                    curveTo(9.908f, 15.108f, 10.0f, 15.333f, 10.0f, 15.6f)
                    curveTo(10.0f, 15.867f, 9.9f, 16.1f, 9.7f, 16.3f)
                    curveTo(9.516f, 16.483f, 9.283f, 16.575f, 9.0f, 16.575f)
                    curveTo(8.716f, 16.575f, 8.483f, 16.483f, 8.3f, 16.3f)
                    lineTo(3.7f, 11.7f)
                    curveTo(3.6f, 11.6f, 3.529f, 11.492f, 3.488f, 11.375f)
                    curveTo(3.446f, 11.258f, 3.425f, 11.133f, 3.425f, 11.0f)
                    curveTo(3.425f, 10.867f, 3.446f, 10.742f, 3.488f, 10.625f)
                    curveTo(3.529f, 10.508f, 3.6f, 10.4f, 3.7f, 10.3f)
                    lineTo(8.325f, 5.675f)
                    curveTo(8.508f, 5.492f, 8.733f, 5.4f, 9.0f, 5.4f)
                    curveTo(9.266f, 5.4f, 9.5f, 5.5f, 9.7f, 5.7f)
                    curveTo(9.883f, 5.883f, 9.975f, 6.117f, 9.975f, 6.4f)
                    curveTo(9.975f, 6.683f, 9.883f, 6.917f, 9.7f, 7.1f)
                    lineTo(6.8f, 10.0f)
                    horizontalLineTo(16.0f)
                    curveTo(17.383f, 10.0f, 18.563f, 10.487f, 19.538f, 11.462f)
                    curveTo(20.513f, 12.437f, 21.0f, 13.617f, 21.0f, 15.0f)
                    verticalLineTo(18.0f)
                    curveTo(21.0f, 18.283f, 20.904f, 18.521f, 20.712f, 18.712f)
                    curveTo(20.521f, 18.904f, 20.283f, 19.0f, 20.0f, 19.0f)
                    close()
                }
            }
        }
        .build()
        return replyOutlined!!
    }

private var replyOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Reply, contentDescription = "")
    }
}
