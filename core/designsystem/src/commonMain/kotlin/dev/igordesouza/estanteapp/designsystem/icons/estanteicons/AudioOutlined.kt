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

val EstanteIcons.Outlined.Audio: ImageVector
    get() {
        if (audioOutlined != null) {
            return audioOutlined!!
        }
        audioOutlined = Builder(name = "audioOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(5.0f, 21.0f)
                    curveTo(4.45f, 21.0f, 3.979f, 20.804f, 3.587f, 20.413f)
                    curveTo(3.196f, 20.021f, 3.0f, 19.55f, 3.0f, 19.0f)
                    verticalLineTo(12.0f)
                    curveTo(3.0f, 10.75f, 3.237f, 9.579f, 3.712f, 8.487f)
                    curveTo(4.187f, 7.396f, 4.829f, 6.446f, 5.638f, 5.637f)
                    curveTo(6.446f, 4.829f, 7.396f, 4.187f, 8.488f, 3.712f)
                    curveTo(9.579f, 3.237f, 10.75f, 3.0f, 12.0f, 3.0f)
                    curveTo(13.25f, 3.0f, 14.421f, 3.237f, 15.513f, 3.712f)
                    curveTo(16.604f, 4.187f, 17.554f, 4.829f, 18.363f, 5.637f)
                    curveTo(19.171f, 6.446f, 19.813f, 7.396f, 20.288f, 8.487f)
                    curveTo(20.763f, 9.579f, 21.0f, 10.75f, 21.0f, 12.0f)
                    verticalLineTo(19.0f)
                    curveTo(21.0f, 19.55f, 20.804f, 20.021f, 20.413f, 20.413f)
                    curveTo(20.021f, 20.804f, 19.55f, 21.0f, 19.0f, 21.0f)
                    horizontalLineTo(17.0f)
                    curveTo(16.45f, 21.0f, 15.979f, 20.804f, 15.588f, 20.413f)
                    curveTo(15.196f, 20.021f, 15.0f, 19.55f, 15.0f, 19.0f)
                    verticalLineTo(15.0f)
                    curveTo(15.0f, 14.45f, 15.196f, 13.979f, 15.588f, 13.587f)
                    curveTo(15.979f, 13.196f, 16.45f, 13.0f, 17.0f, 13.0f)
                    horizontalLineTo(19.0f)
                    verticalLineTo(12.0f)
                    curveTo(19.0f, 10.05f, 18.321f, 8.396f, 16.962f, 7.037f)
                    curveTo(15.604f, 5.679f, 13.95f, 5.0f, 12.0f, 5.0f)
                    curveTo(10.05f, 5.0f, 8.396f, 5.679f, 7.038f, 7.037f)
                    curveTo(5.679f, 8.396f, 5.0f, 10.05f, 5.0f, 12.0f)
                    verticalLineTo(13.0f)
                    horizontalLineTo(7.0f)
                    curveTo(7.55f, 13.0f, 8.021f, 13.196f, 8.412f, 13.587f)
                    curveTo(8.804f, 13.979f, 9.0f, 14.45f, 9.0f, 15.0f)
                    verticalLineTo(19.0f)
                    curveTo(9.0f, 19.55f, 8.804f, 20.021f, 8.412f, 20.413f)
                    curveTo(8.021f, 20.804f, 7.55f, 21.0f, 7.0f, 21.0f)
                    horizontalLineTo(5.0f)
                    close()
                    moveTo(5.0f, 19.0f)
                    horizontalLineTo(7.0f)
                    verticalLineTo(15.0f)
                    horizontalLineTo(5.0f)
                    verticalLineTo(19.0f)
                    close()
                    moveTo(17.0f, 19.0f)
                    horizontalLineTo(19.0f)
                    verticalLineTo(15.0f)
                    horizontalLineTo(17.0f)
                    verticalLineTo(19.0f)
                    close()
                }
            }
        }
        .build()
        return audioOutlined!!
    }

private var audioOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Audio, contentDescription = "")
    }
}
