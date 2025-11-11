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

val EstanteIcons.Outlined.Delete: ImageVector
    get() {
        if (deleteOutlined != null) {
            return deleteOutlined!!
        }
        deleteOutlined = Builder(name = "deleteOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(7.0f, 21.0f)
                    curveTo(6.45f, 21.0f, 5.979f, 20.804f, 5.588f, 20.413f)
                    curveTo(5.196f, 20.021f, 5.0f, 19.55f, 5.0f, 19.0f)
                    verticalLineTo(6.0f)
                    curveTo(4.717f, 6.0f, 4.479f, 5.904f, 4.287f, 5.713f)
                    curveTo(4.096f, 5.521f, 4.0f, 5.283f, 4.0f, 5.0f)
                    curveTo(4.0f, 4.717f, 4.096f, 4.479f, 4.287f, 4.287f)
                    curveTo(4.479f, 4.096f, 4.717f, 4.0f, 5.0f, 4.0f)
                    horizontalLineTo(9.0f)
                    curveTo(9.0f, 3.717f, 9.096f, 3.479f, 9.288f, 3.287f)
                    curveTo(9.479f, 3.096f, 9.717f, 3.0f, 10.0f, 3.0f)
                    horizontalLineTo(14.0f)
                    curveTo(14.283f, 3.0f, 14.521f, 3.096f, 14.713f, 3.287f)
                    curveTo(14.904f, 3.479f, 15.0f, 3.717f, 15.0f, 4.0f)
                    horizontalLineTo(19.0f)
                    curveTo(19.283f, 4.0f, 19.521f, 4.096f, 19.712f, 4.287f)
                    curveTo(19.904f, 4.479f, 20.0f, 4.717f, 20.0f, 5.0f)
                    curveTo(20.0f, 5.283f, 19.904f, 5.521f, 19.712f, 5.713f)
                    curveTo(19.521f, 5.904f, 19.283f, 6.0f, 19.0f, 6.0f)
                    verticalLineTo(19.0f)
                    curveTo(19.0f, 19.55f, 18.804f, 20.021f, 18.413f, 20.413f)
                    curveTo(18.021f, 20.804f, 17.55f, 21.0f, 17.0f, 21.0f)
                    horizontalLineTo(7.0f)
                    close()
                    moveTo(7.0f, 6.0f)
                    verticalLineTo(19.0f)
                    horizontalLineTo(17.0f)
                    verticalLineTo(6.0f)
                    horizontalLineTo(7.0f)
                    close()
                    moveTo(9.0f, 16.0f)
                    curveTo(9.0f, 16.283f, 9.096f, 16.521f, 9.288f, 16.712f)
                    curveTo(9.479f, 16.904f, 9.717f, 17.0f, 10.0f, 17.0f)
                    curveTo(10.283f, 17.0f, 10.521f, 16.904f, 10.713f, 16.712f)
                    curveTo(10.904f, 16.521f, 11.0f, 16.283f, 11.0f, 16.0f)
                    verticalLineTo(9.0f)
                    curveTo(11.0f, 8.717f, 10.904f, 8.479f, 10.713f, 8.287f)
                    curveTo(10.521f, 8.096f, 10.283f, 8.0f, 10.0f, 8.0f)
                    curveTo(9.717f, 8.0f, 9.479f, 8.096f, 9.288f, 8.287f)
                    curveTo(9.096f, 8.479f, 9.0f, 8.717f, 9.0f, 9.0f)
                    verticalLineTo(16.0f)
                    close()
                    moveTo(13.0f, 16.0f)
                    curveTo(13.0f, 16.283f, 13.096f, 16.521f, 13.288f, 16.712f)
                    curveTo(13.479f, 16.904f, 13.717f, 17.0f, 14.0f, 17.0f)
                    curveTo(14.283f, 17.0f, 14.521f, 16.904f, 14.713f, 16.712f)
                    curveTo(14.904f, 16.521f, 15.0f, 16.283f, 15.0f, 16.0f)
                    verticalLineTo(9.0f)
                    curveTo(15.0f, 8.717f, 14.904f, 8.479f, 14.713f, 8.287f)
                    curveTo(14.521f, 8.096f, 14.283f, 8.0f, 14.0f, 8.0f)
                    curveTo(13.717f, 8.0f, 13.479f, 8.096f, 13.288f, 8.287f)
                    curveTo(13.096f, 8.479f, 13.0f, 8.717f, 13.0f, 9.0f)
                    verticalLineTo(16.0f)
                    close()
                }
            }
        }
        .build()
        return deleteOutlined!!
    }

private var deleteOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Delete, contentDescription = "")
    }
}
