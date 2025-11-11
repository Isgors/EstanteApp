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

val EstanteIcons.Outlined.More: ImageVector
    get() {
        if (moreOutlined != null) {
            return moreOutlined!!
        }
        moreOutlined = Builder(name = "moreOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 20.0f)
                    curveTo(11.45f, 20.0f, 10.979f, 19.804f, 10.588f, 19.413f)
                    curveTo(10.196f, 19.021f, 10.0f, 18.55f, 10.0f, 18.0f)
                    curveTo(10.0f, 17.45f, 10.196f, 16.979f, 10.588f, 16.587f)
                    curveTo(10.979f, 16.196f, 11.45f, 16.0f, 12.0f, 16.0f)
                    curveTo(12.55f, 16.0f, 13.021f, 16.196f, 13.413f, 16.587f)
                    curveTo(13.804f, 16.979f, 14.0f, 17.45f, 14.0f, 18.0f)
                    curveTo(14.0f, 18.55f, 13.804f, 19.021f, 13.413f, 19.413f)
                    curveTo(13.021f, 19.804f, 12.55f, 20.0f, 12.0f, 20.0f)
                    close()
                    moveTo(12.0f, 14.0f)
                    curveTo(11.45f, 14.0f, 10.979f, 13.804f, 10.588f, 13.412f)
                    curveTo(10.196f, 13.021f, 10.0f, 12.55f, 10.0f, 12.0f)
                    curveTo(10.0f, 11.45f, 10.196f, 10.979f, 10.588f, 10.587f)
                    curveTo(10.979f, 10.196f, 11.45f, 10.0f, 12.0f, 10.0f)
                    curveTo(12.55f, 10.0f, 13.021f, 10.196f, 13.413f, 10.587f)
                    curveTo(13.804f, 10.979f, 14.0f, 11.45f, 14.0f, 12.0f)
                    curveTo(14.0f, 12.55f, 13.804f, 13.021f, 13.413f, 13.412f)
                    curveTo(13.021f, 13.804f, 12.55f, 14.0f, 12.0f, 14.0f)
                    close()
                    moveTo(12.0f, 8.0f)
                    curveTo(11.45f, 8.0f, 10.979f, 7.804f, 10.588f, 7.412f)
                    curveTo(10.196f, 7.021f, 10.0f, 6.55f, 10.0f, 6.0f)
                    curveTo(10.0f, 5.45f, 10.196f, 4.979f, 10.588f, 4.588f)
                    curveTo(10.979f, 4.196f, 11.45f, 4.0f, 12.0f, 4.0f)
                    curveTo(12.55f, 4.0f, 13.021f, 4.196f, 13.413f, 4.588f)
                    curveTo(13.804f, 4.979f, 14.0f, 5.45f, 14.0f, 6.0f)
                    curveTo(14.0f, 6.55f, 13.804f, 7.021f, 13.413f, 7.412f)
                    curveTo(13.021f, 7.804f, 12.55f, 8.0f, 12.0f, 8.0f)
                    close()
                }
            }
        }
        .build()
        return moreOutlined!!
    }

private var moreOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.More, contentDescription = "")
    }
}
