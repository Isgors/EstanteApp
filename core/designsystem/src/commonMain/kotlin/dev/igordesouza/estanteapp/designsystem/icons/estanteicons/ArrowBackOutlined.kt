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

val EstanteIcons.Outlined.ArrowBack: ImageVector
    get() {
        if (arrowBackOutlined != null) {
            return arrowBackOutlined!!
        }
        arrowBackOutlined = Builder(name = "arrowBackOutlined", defaultWidth = 24.0.dp,
                defaultHeight = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(10.875f, 19.3f)
                    lineTo(4.275f, 12.7f)
                    curveTo(4.175f, 12.6f, 4.104f, 12.492f, 4.062f, 12.375f)
                    curveTo(4.021f, 12.258f, 4.0f, 12.133f, 4.0f, 12.0f)
                    curveTo(4.0f, 11.867f, 4.021f, 11.742f, 4.062f, 11.625f)
                    curveTo(4.104f, 11.508f, 4.175f, 11.4f, 4.275f, 11.3f)
                    lineTo(10.875f, 4.7f)
                    curveTo(11.058f, 4.517f, 11.287f, 4.421f, 11.562f, 4.412f)
                    curveTo(11.837f, 4.404f, 12.075f, 4.5f, 12.275f, 4.7f)
                    curveTo(12.475f, 4.883f, 12.579f, 5.112f, 12.588f, 5.387f)
                    curveTo(12.596f, 5.662f, 12.5f, 5.9f, 12.3f, 6.1f)
                    lineTo(7.4f, 11.0f)
                    horizontalLineTo(18.575f)
                    curveTo(18.858f, 11.0f, 19.096f, 11.096f, 19.288f, 11.287f)
                    curveTo(19.479f, 11.479f, 19.575f, 11.717f, 19.575f, 12.0f)
                    curveTo(19.575f, 12.283f, 19.479f, 12.521f, 19.288f, 12.712f)
                    curveTo(19.096f, 12.904f, 18.858f, 13.0f, 18.575f, 13.0f)
                    horizontalLineTo(7.4f)
                    lineTo(12.3f, 17.9f)
                    curveTo(12.483f, 18.083f, 12.579f, 18.317f, 12.588f, 18.6f)
                    curveTo(12.596f, 18.883f, 12.5f, 19.117f, 12.3f, 19.3f)
                    curveTo(12.117f, 19.5f, 11.883f, 19.6f, 11.6f, 19.6f)
                    curveTo(11.317f, 19.6f, 11.075f, 19.5f, 10.875f, 19.3f)
                    close()
                }
            }
        }
        .build()
        return arrowBackOutlined!!
    }

private var arrowBackOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.ArrowBack, contentDescription = "")
    }
}
