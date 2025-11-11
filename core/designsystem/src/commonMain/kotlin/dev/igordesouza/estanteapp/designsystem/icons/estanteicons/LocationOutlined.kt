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

val EstanteIcons.Outlined.Location: ImageVector
    get() {
        if (locationOutlined != null) {
            return locationOutlined!!
        }
        locationOutlined = Builder(name = "locationOutlined", defaultWidth = 24.0.dp, defaultHeight
                = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 12.0f)
                    curveTo(12.55f, 12.0f, 13.021f, 11.804f, 13.413f, 11.412f)
                    curveTo(13.804f, 11.021f, 14.0f, 10.55f, 14.0f, 10.0f)
                    curveTo(14.0f, 9.45f, 13.804f, 8.979f, 13.413f, 8.587f)
                    curveTo(13.021f, 8.196f, 12.55f, 8.0f, 12.0f, 8.0f)
                    curveTo(11.45f, 8.0f, 10.979f, 8.196f, 10.588f, 8.587f)
                    curveTo(10.196f, 8.979f, 10.0f, 9.45f, 10.0f, 10.0f)
                    curveTo(10.0f, 10.55f, 10.196f, 11.021f, 10.588f, 11.412f)
                    curveTo(10.979f, 11.804f, 11.45f, 12.0f, 12.0f, 12.0f)
                    close()
                    moveTo(12.0f, 19.35f)
                    curveTo(14.033f, 17.483f, 15.542f, 15.787f, 16.525f, 14.262f)
                    curveTo(17.508f, 12.737f, 18.0f, 11.383f, 18.0f, 10.2f)
                    curveTo(18.0f, 8.383f, 17.421f, 6.896f, 16.262f, 5.737f)
                    curveTo(15.104f, 4.579f, 13.683f, 4.0f, 12.0f, 4.0f)
                    curveTo(10.317f, 4.0f, 8.896f, 4.579f, 7.737f, 5.737f)
                    curveTo(6.579f, 6.896f, 6.0f, 8.383f, 6.0f, 10.2f)
                    curveTo(6.0f, 11.383f, 6.492f, 12.737f, 7.475f, 14.262f)
                    curveTo(8.458f, 15.787f, 9.967f, 17.483f, 12.0f, 19.35f)
                    close()
                    moveTo(12.0f, 21.625f)
                    curveTo(11.867f, 21.625f, 11.733f, 21.6f, 11.6f, 21.55f)
                    curveTo(11.467f, 21.5f, 11.35f, 21.433f, 11.25f, 21.35f)
                    curveTo(8.817f, 19.2f, 7.0f, 17.204f, 5.8f, 15.363f)
                    curveTo(4.6f, 13.521f, 4.0f, 11.8f, 4.0f, 10.2f)
                    curveTo(4.0f, 7.7f, 4.804f, 5.708f, 6.413f, 4.225f)
                    curveTo(8.021f, 2.742f, 9.883f, 2.0f, 12.0f, 2.0f)
                    curveTo(14.117f, 2.0f, 15.979f, 2.742f, 17.587f, 4.225f)
                    curveTo(19.196f, 5.708f, 20.0f, 7.7f, 20.0f, 10.2f)
                    curveTo(20.0f, 11.8f, 19.4f, 13.521f, 18.2f, 15.363f)
                    curveTo(17.0f, 17.204f, 15.183f, 19.2f, 12.75f, 21.35f)
                    curveTo(12.65f, 21.433f, 12.533f, 21.5f, 12.4f, 21.55f)
                    curveTo(12.267f, 21.6f, 12.133f, 21.625f, 12.0f, 21.625f)
                    close()
                }
            }
        }
        .build()
        return locationOutlined!!
    }

private var locationOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Location, contentDescription = "")
    }
}
