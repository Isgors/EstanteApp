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

val EstanteIcons.Outlined.Edit: ImageVector
    get() {
        if (editOutlined != null) {
            return editOutlined!!
        }
        editOutlined = Builder(name = "editOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(5.0f, 19.0f)
                    horizontalLineTo(6.4f)
                    lineTo(15.025f, 10.375f)
                    lineTo(13.625f, 8.975f)
                    lineTo(5.0f, 17.6f)
                    verticalLineTo(19.0f)
                    close()
                    moveTo(19.3f, 8.925f)
                    lineTo(15.05f, 4.725f)
                    lineTo(16.45f, 3.325f)
                    curveTo(16.833f, 2.942f, 17.304f, 2.75f, 17.863f, 2.75f)
                    curveTo(18.421f, 2.75f, 18.892f, 2.942f, 19.275f, 3.325f)
                    lineTo(20.675f, 4.725f)
                    curveTo(21.058f, 5.108f, 21.258f, 5.571f, 21.275f, 6.113f)
                    curveTo(21.292f, 6.654f, 21.108f, 7.117f, 20.725f, 7.5f)
                    lineTo(19.3f, 8.925f)
                    close()
                    moveTo(4.0f, 21.0f)
                    curveTo(3.717f, 21.0f, 3.479f, 20.904f, 3.288f, 20.712f)
                    curveTo(3.096f, 20.521f, 3.0f, 20.283f, 3.0f, 20.0f)
                    verticalLineTo(17.175f)
                    curveTo(3.0f, 17.042f, 3.025f, 16.913f, 3.075f, 16.788f)
                    curveTo(3.125f, 16.663f, 3.2f, 16.55f, 3.3f, 16.45f)
                    lineTo(13.6f, 6.15f)
                    lineTo(17.85f, 10.4f)
                    lineTo(7.55f, 20.7f)
                    curveTo(7.45f, 20.8f, 7.338f, 20.875f, 7.213f, 20.925f)
                    curveTo(7.088f, 20.975f, 6.958f, 21.0f, 6.825f, 21.0f)
                    horizontalLineTo(4.0f)
                    close()
                }
            }
        }
        .build()
        return editOutlined!!
    }

private var editOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Edit, contentDescription = "")
    }
}
