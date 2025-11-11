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

val EstanteIcons.Outlined.Privacy: ImageVector
    get() {
        if (privacyOutlined != null) {
            return privacyOutlined!!
        }
        privacyOutlined = Builder(name = "privacyOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(6.0f, 22.0f)
                    curveTo(5.45f, 22.0f, 4.979f, 21.804f, 4.588f, 21.413f)
                    curveTo(4.196f, 21.021f, 4.0f, 20.55f, 4.0f, 20.0f)
                    verticalLineTo(10.0f)
                    curveTo(4.0f, 9.45f, 4.196f, 8.979f, 4.588f, 8.587f)
                    curveTo(4.979f, 8.196f, 5.45f, 8.0f, 6.0f, 8.0f)
                    horizontalLineTo(7.0f)
                    verticalLineTo(6.0f)
                    curveTo(7.0f, 4.617f, 7.488f, 3.437f, 8.463f, 2.462f)
                    curveTo(9.438f, 1.487f, 10.617f, 1.0f, 12.0f, 1.0f)
                    curveTo(13.383f, 1.0f, 14.563f, 1.487f, 15.538f, 2.462f)
                    curveTo(16.513f, 3.437f, 17.0f, 4.617f, 17.0f, 6.0f)
                    verticalLineTo(8.0f)
                    horizontalLineTo(18.0f)
                    curveTo(18.55f, 8.0f, 19.021f, 8.196f, 19.413f, 8.587f)
                    curveTo(19.804f, 8.979f, 20.0f, 9.45f, 20.0f, 10.0f)
                    verticalLineTo(20.0f)
                    curveTo(20.0f, 20.55f, 19.804f, 21.021f, 19.413f, 21.413f)
                    curveTo(19.021f, 21.804f, 18.55f, 22.0f, 18.0f, 22.0f)
                    horizontalLineTo(6.0f)
                    close()
                    moveTo(6.0f, 20.0f)
                    horizontalLineTo(18.0f)
                    verticalLineTo(10.0f)
                    horizontalLineTo(6.0f)
                    verticalLineTo(20.0f)
                    close()
                    moveTo(12.0f, 17.0f)
                    curveTo(12.55f, 17.0f, 13.021f, 16.804f, 13.413f, 16.413f)
                    curveTo(13.804f, 16.021f, 14.0f, 15.55f, 14.0f, 15.0f)
                    curveTo(14.0f, 14.45f, 13.804f, 13.979f, 13.413f, 13.587f)
                    curveTo(13.021f, 13.196f, 12.55f, 13.0f, 12.0f, 13.0f)
                    curveTo(11.45f, 13.0f, 10.979f, 13.196f, 10.588f, 13.587f)
                    curveTo(10.196f, 13.979f, 10.0f, 14.45f, 10.0f, 15.0f)
                    curveTo(10.0f, 15.55f, 10.196f, 16.021f, 10.588f, 16.413f)
                    curveTo(10.979f, 16.804f, 11.45f, 17.0f, 12.0f, 17.0f)
                    close()
                    moveTo(9.0f, 8.0f)
                    horizontalLineTo(15.0f)
                    verticalLineTo(6.0f)
                    curveTo(15.0f, 5.167f, 14.708f, 4.458f, 14.125f, 3.875f)
                    curveTo(13.542f, 3.292f, 12.833f, 3.0f, 12.0f, 3.0f)
                    curveTo(11.167f, 3.0f, 10.458f, 3.292f, 9.875f, 3.875f)
                    curveTo(9.292f, 4.458f, 9.0f, 5.167f, 9.0f, 6.0f)
                    verticalLineTo(8.0f)
                    close()
                }
            }
        }
        .build()
        return privacyOutlined!!
    }

private var privacyOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Privacy, contentDescription = "")
    }
}
