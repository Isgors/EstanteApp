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

val EstanteIcons.Outlined.Download: ImageVector
    get() {
        if (downloadOutlined != null) {
            return downloadOutlined!!
        }
        downloadOutlined = Builder(name = "downloadOutlined", defaultWidth = 24.0.dp, defaultHeight
                = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 15.575f)
                    curveTo(11.867f, 15.575f, 11.742f, 15.554f, 11.625f, 15.512f)
                    curveTo(11.508f, 15.471f, 11.4f, 15.4f, 11.3f, 15.3f)
                    lineTo(7.7f, 11.7f)
                    curveTo(7.517f, 11.517f, 7.425f, 11.283f, 7.425f, 11.0f)
                    curveTo(7.425f, 10.717f, 7.517f, 10.483f, 7.7f, 10.3f)
                    curveTo(7.883f, 10.117f, 8.121f, 10.021f, 8.412f, 10.012f)
                    curveTo(8.704f, 10.004f, 8.942f, 10.092f, 9.125f, 10.275f)
                    lineTo(11.0f, 12.15f)
                    verticalLineTo(5.0f)
                    curveTo(11.0f, 4.717f, 11.096f, 4.479f, 11.288f, 4.287f)
                    curveTo(11.479f, 4.096f, 11.717f, 4.0f, 12.0f, 4.0f)
                    curveTo(12.283f, 4.0f, 12.521f, 4.096f, 12.713f, 4.287f)
                    curveTo(12.904f, 4.479f, 13.0f, 4.717f, 13.0f, 5.0f)
                    verticalLineTo(12.15f)
                    lineTo(14.875f, 10.275f)
                    curveTo(15.058f, 10.092f, 15.296f, 10.004f, 15.588f, 10.012f)
                    curveTo(15.879f, 10.021f, 16.117f, 10.117f, 16.3f, 10.3f)
                    curveTo(16.483f, 10.483f, 16.575f, 10.717f, 16.575f, 11.0f)
                    curveTo(16.575f, 11.283f, 16.483f, 11.517f, 16.3f, 11.7f)
                    lineTo(12.7f, 15.3f)
                    curveTo(12.6f, 15.4f, 12.492f, 15.471f, 12.375f, 15.512f)
                    curveTo(12.258f, 15.554f, 12.133f, 15.575f, 12.0f, 15.575f)
                    close()
                    moveTo(6.0f, 20.0f)
                    curveTo(5.45f, 20.0f, 4.979f, 19.804f, 4.588f, 19.413f)
                    curveTo(4.196f, 19.021f, 4.0f, 18.55f, 4.0f, 18.0f)
                    verticalLineTo(16.0f)
                    curveTo(4.0f, 15.717f, 4.096f, 15.479f, 4.287f, 15.287f)
                    curveTo(4.479f, 15.096f, 4.717f, 15.0f, 5.0f, 15.0f)
                    curveTo(5.283f, 15.0f, 5.521f, 15.096f, 5.713f, 15.287f)
                    curveTo(5.904f, 15.479f, 6.0f, 15.717f, 6.0f, 16.0f)
                    verticalLineTo(18.0f)
                    horizontalLineTo(18.0f)
                    verticalLineTo(16.0f)
                    curveTo(18.0f, 15.717f, 18.096f, 15.479f, 18.288f, 15.287f)
                    curveTo(18.479f, 15.096f, 18.717f, 15.0f, 19.0f, 15.0f)
                    curveTo(19.283f, 15.0f, 19.521f, 15.096f, 19.712f, 15.287f)
                    curveTo(19.904f, 15.479f, 20.0f, 15.717f, 20.0f, 16.0f)
                    verticalLineTo(18.0f)
                    curveTo(20.0f, 18.55f, 19.804f, 19.021f, 19.413f, 19.413f)
                    curveTo(19.021f, 19.804f, 18.55f, 20.0f, 18.0f, 20.0f)
                    horizontalLineTo(6.0f)
                    close()
                }
            }
        }
        .build()
        return downloadOutlined!!
    }

private var downloadOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Download, contentDescription = "")
    }
}
