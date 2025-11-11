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

val EstanteIcons.Outlined.Cell: ImageVector
    get() {
        if (cellOutlined != null) {
            return cellOutlined!!
        }
        cellOutlined = Builder(name = "cellOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(19.95f, 21.0f)
                    curveTo(17.8f, 21.0f, 15.704f, 20.521f, 13.663f, 19.562f)
                    curveTo(11.621f, 18.604f, 9.813f, 17.337f, 8.238f, 15.762f)
                    curveTo(6.663f, 14.187f, 5.396f, 12.379f, 4.438f, 10.337f)
                    curveTo(3.479f, 8.296f, 3.0f, 6.2f, 3.0f, 4.05f)
                    curveTo(3.0f, 3.75f, 3.1f, 3.5f, 3.3f, 3.3f)
                    curveTo(3.5f, 3.1f, 3.75f, 3.0f, 4.05f, 3.0f)
                    horizontalLineTo(8.1f)
                    curveTo(8.333f, 3.0f, 8.542f, 3.075f, 8.725f, 3.225f)
                    curveTo(8.908f, 3.375f, 9.017f, 3.567f, 9.05f, 3.8f)
                    lineTo(9.7f, 7.3f)
                    curveTo(9.733f, 7.533f, 9.729f, 7.746f, 9.688f, 7.937f)
                    curveTo(9.646f, 8.129f, 9.55f, 8.3f, 9.4f, 8.45f)
                    lineTo(6.975f, 10.9f)
                    curveTo(7.675f, 12.1f, 8.554f, 13.225f, 9.613f, 14.275f)
                    curveTo(10.671f, 15.325f, 11.833f, 16.233f, 13.1f, 17.0f)
                    lineTo(15.45f, 14.65f)
                    curveTo(15.6f, 14.5f, 15.796f, 14.387f, 16.038f, 14.312f)
                    curveTo(16.279f, 14.237f, 16.517f, 14.217f, 16.75f, 14.25f)
                    lineTo(20.2f, 14.95f)
                    curveTo(20.433f, 15.0f, 20.625f, 15.112f, 20.775f, 15.287f)
                    curveTo(20.925f, 15.462f, 21.0f, 15.667f, 21.0f, 15.9f)
                    verticalLineTo(19.95f)
                    curveTo(21.0f, 20.25f, 20.9f, 20.5f, 20.7f, 20.7f)
                    curveTo(20.5f, 20.9f, 20.25f, 21.0f, 19.95f, 21.0f)
                    close()
                    moveTo(6.025f, 9.0f)
                    lineTo(7.675f, 7.35f)
                    lineTo(7.25f, 5.0f)
                    horizontalLineTo(5.025f)
                    curveTo(5.108f, 5.683f, 5.225f, 6.358f, 5.375f, 7.025f)
                    curveTo(5.525f, 7.692f, 5.742f, 8.35f, 6.025f, 9.0f)
                    close()
                    moveTo(19.0f, 18.95f)
                    verticalLineTo(16.75f)
                    lineTo(16.65f, 16.275f)
                    lineTo(14.975f, 17.95f)
                    curveTo(15.625f, 18.233f, 16.288f, 18.458f, 16.963f, 18.625f)
                    curveTo(17.638f, 18.792f, 18.317f, 18.9f, 19.0f, 18.95f)
                    close()
                }
            }
        }
        .build()
        return cellOutlined!!
    }

private var cellOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Cell, contentDescription = "")
    }
}
