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

val EstanteIcons.Outlined.AddImage: ImageVector
    get() {
        if (addImageOutlined != null) {
            return addImageOutlined!!
        }
        addImageOutlined = Builder(name = "addImageOutlined", defaultWidth = 24.0.dp, defaultHeight
                = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF1C1B1F)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(5.0f, 21.0f)
                    curveTo(4.45f, 21.0f, 3.979f, 20.804f, 3.587f, 20.413f)
                    curveTo(3.196f, 20.021f, 3.0f, 19.55f, 3.0f, 19.0f)
                    verticalLineTo(5.0f)
                    curveTo(3.0f, 4.45f, 3.196f, 3.979f, 3.587f, 3.587f)
                    curveTo(3.979f, 3.196f, 4.45f, 3.0f, 5.0f, 3.0f)
                    horizontalLineTo(13.0f)
                    curveTo(13.283f, 3.0f, 13.521f, 3.096f, 13.713f, 3.287f)
                    curveTo(13.904f, 3.479f, 14.0f, 3.717f, 14.0f, 4.0f)
                    curveTo(14.0f, 4.283f, 13.904f, 4.521f, 13.713f, 4.712f)
                    curveTo(13.521f, 4.904f, 13.283f, 5.0f, 13.0f, 5.0f)
                    horizontalLineTo(5.0f)
                    verticalLineTo(19.0f)
                    horizontalLineTo(19.0f)
                    verticalLineTo(11.0f)
                    curveTo(19.0f, 10.717f, 19.096f, 10.479f, 19.288f, 10.287f)
                    curveTo(19.479f, 10.096f, 19.717f, 10.0f, 20.0f, 10.0f)
                    curveTo(20.283f, 10.0f, 20.521f, 10.096f, 20.712f, 10.287f)
                    curveTo(20.904f, 10.479f, 21.0f, 10.717f, 21.0f, 11.0f)
                    verticalLineTo(19.0f)
                    curveTo(21.0f, 19.55f, 20.804f, 20.021f, 20.413f, 20.413f)
                    curveTo(20.021f, 20.804f, 19.55f, 21.0f, 19.0f, 21.0f)
                    horizontalLineTo(5.0f)
                    close()
                    moveTo(18.0f, 9.0f)
                    curveTo(17.717f, 9.0f, 17.479f, 8.904f, 17.288f, 8.712f)
                    curveTo(17.096f, 8.521f, 17.0f, 8.283f, 17.0f, 8.0f)
                    verticalLineTo(7.0f)
                    horizontalLineTo(16.0f)
                    curveTo(15.717f, 7.0f, 15.479f, 6.904f, 15.288f, 6.713f)
                    curveTo(15.096f, 6.521f, 15.0f, 6.283f, 15.0f, 6.0f)
                    curveTo(15.0f, 5.717f, 15.096f, 5.479f, 15.288f, 5.287f)
                    curveTo(15.479f, 5.096f, 15.717f, 5.0f, 16.0f, 5.0f)
                    horizontalLineTo(17.0f)
                    verticalLineTo(4.0f)
                    curveTo(17.0f, 3.717f, 17.096f, 3.479f, 17.288f, 3.287f)
                    curveTo(17.479f, 3.096f, 17.717f, 3.0f, 18.0f, 3.0f)
                    curveTo(18.283f, 3.0f, 18.521f, 3.096f, 18.712f, 3.287f)
                    curveTo(18.904f, 3.479f, 19.0f, 3.717f, 19.0f, 4.0f)
                    verticalLineTo(5.0f)
                    horizontalLineTo(20.0f)
                    curveTo(20.283f, 5.0f, 20.521f, 5.096f, 20.712f, 5.287f)
                    curveTo(20.904f, 5.479f, 21.0f, 5.717f, 21.0f, 6.0f)
                    curveTo(21.0f, 6.283f, 20.904f, 6.521f, 20.712f, 6.713f)
                    curveTo(20.521f, 6.904f, 20.283f, 7.0f, 20.0f, 7.0f)
                    horizontalLineTo(19.0f)
                    verticalLineTo(8.0f)
                    curveTo(19.0f, 8.283f, 18.904f, 8.521f, 18.712f, 8.712f)
                    curveTo(18.521f, 8.904f, 18.283f, 9.0f, 18.0f, 9.0f)
                    close()
                    moveTo(7.0f, 17.0f)
                    horizontalLineTo(17.0f)
                    curveTo(17.2f, 17.0f, 17.35f, 16.908f, 17.45f, 16.725f)
                    curveTo(17.55f, 16.542f, 17.533f, 16.367f, 17.4f, 16.2f)
                    lineTo(14.65f, 12.525f)
                    curveTo(14.55f, 12.392f, 14.417f, 12.325f, 14.25f, 12.325f)
                    curveTo(14.083f, 12.325f, 13.95f, 12.392f, 13.85f, 12.525f)
                    lineTo(11.25f, 16.0f)
                    lineTo(9.4f, 13.525f)
                    curveTo(9.3f, 13.392f, 9.167f, 13.325f, 9.0f, 13.325f)
                    curveTo(8.833f, 13.325f, 8.7f, 13.392f, 8.6f, 13.525f)
                    lineTo(6.6f, 16.2f)
                    curveTo(6.467f, 16.367f, 6.45f, 16.542f, 6.55f, 16.725f)
                    curveTo(6.65f, 16.908f, 6.8f, 17.0f, 7.0f, 17.0f)
                    close()
                }
            }
        }
        .build()
        return addImageOutlined!!
    }

private var addImageOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.AddImage, contentDescription = "")
    }
}
