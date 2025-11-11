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

val EstanteIcons.Outlined.Search: ImageVector
    get() {
        if (searchOutlined != null) {
            return searchOutlined!!
        }
        searchOutlined = Builder(name = "searchOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(18.9f, 20.3f)
                    lineTo(13.3f, 14.7f)
                    curveTo(12.8f, 15.1f, 12.225f, 15.417f, 11.575f, 15.65f)
                    curveTo(10.925f, 15.883f, 10.233f, 16.0f, 9.5f, 16.0f)
                    curveTo(7.683f, 16.0f, 6.146f, 15.371f, 4.888f, 14.113f)
                    curveTo(3.629f, 12.854f, 3.0f, 11.317f, 3.0f, 9.5f)
                    curveTo(3.0f, 7.683f, 3.629f, 6.146f, 4.888f, 4.887f)
                    curveTo(6.146f, 3.629f, 7.683f, 3.0f, 9.5f, 3.0f)
                    curveTo(11.317f, 3.0f, 12.854f, 3.629f, 14.113f, 4.887f)
                    curveTo(15.371f, 6.146f, 16.0f, 7.683f, 16.0f, 9.5f)
                    curveTo(16.0f, 10.233f, 15.883f, 10.925f, 15.65f, 11.575f)
                    curveTo(15.417f, 12.225f, 15.1f, 12.8f, 14.7f, 13.3f)
                    lineTo(20.325f, 18.925f)
                    curveTo(20.508f, 19.108f, 20.6f, 19.333f, 20.6f, 19.6f)
                    curveTo(20.6f, 19.867f, 20.5f, 20.1f, 20.3f, 20.3f)
                    curveTo(20.117f, 20.483f, 19.883f, 20.575f, 19.6f, 20.575f)
                    curveTo(19.317f, 20.575f, 19.083f, 20.483f, 18.9f, 20.3f)
                    close()
                    moveTo(9.5f, 14.0f)
                    curveTo(10.75f, 14.0f, 11.813f, 13.563f, 12.688f, 12.688f)
                    curveTo(13.563f, 11.813f, 14.0f, 10.75f, 14.0f, 9.5f)
                    curveTo(14.0f, 8.25f, 13.563f, 7.187f, 12.688f, 6.312f)
                    curveTo(11.813f, 5.437f, 10.75f, 5.0f, 9.5f, 5.0f)
                    curveTo(8.25f, 5.0f, 7.187f, 5.437f, 6.312f, 6.312f)
                    curveTo(5.437f, 7.187f, 5.0f, 8.25f, 5.0f, 9.5f)
                    curveTo(5.0f, 10.75f, 5.437f, 11.813f, 6.312f, 12.688f)
                    curveTo(7.187f, 13.563f, 8.25f, 14.0f, 9.5f, 14.0f)
                    close()
                }
            }
        }
        .build()
        return searchOutlined!!
    }

private var searchOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Search, contentDescription = "")
    }
}
