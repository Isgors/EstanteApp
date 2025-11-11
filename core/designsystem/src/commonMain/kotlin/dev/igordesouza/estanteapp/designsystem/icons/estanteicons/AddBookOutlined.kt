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
import androidx.compose.ui.graphics.vector.path
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.igordesouza.estanteapp.designsystem.icons.EstanteIcons

val EstanteIcons.Outlined.AddBook: ImageVector
    get() {
        if (addBookOutlined != null) {
            return addBookOutlined!!
        }
        addBookOutlined = Builder(name = "addBookOutlined", defaultWidth = 28.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 28.0f, viewportHeight = 24.0f).apply {
            path(fill = SolidColor(Color(0xFF44474E)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(23.0f, 8.0f)
                curveTo(22.717f, 8.0f, 22.479f, 7.904f, 22.288f, 7.712f)
                curveTo(22.096f, 7.521f, 22.0f, 7.283f, 22.0f, 7.0f)
                verticalLineTo(6.0f)
                horizontalLineTo(21.0f)
                curveTo(20.717f, 6.0f, 20.479f, 5.904f, 20.288f, 5.713f)
                curveTo(20.096f, 5.521f, 20.0f, 5.283f, 20.0f, 5.0f)
                curveTo(20.0f, 4.717f, 20.096f, 4.479f, 20.288f, 4.287f)
                curveTo(20.479f, 4.096f, 20.717f, 4.0f, 21.0f, 4.0f)
                horizontalLineTo(22.0f)
                verticalLineTo(3.0f)
                curveTo(22.0f, 2.717f, 22.096f, 2.479f, 22.288f, 2.287f)
                curveTo(22.479f, 2.096f, 22.717f, 2.0f, 23.0f, 2.0f)
                curveTo(23.283f, 2.0f, 23.521f, 2.096f, 23.712f, 2.287f)
                curveTo(23.904f, 2.479f, 24.0f, 2.717f, 24.0f, 3.0f)
                verticalLineTo(4.0f)
                horizontalLineTo(25.0f)
                curveTo(25.283f, 4.0f, 25.521f, 4.096f, 25.712f, 4.287f)
                curveTo(25.904f, 4.479f, 26.0f, 4.717f, 26.0f, 5.0f)
                curveTo(26.0f, 5.283f, 25.904f, 5.521f, 25.712f, 5.713f)
                curveTo(25.521f, 5.904f, 25.283f, 6.0f, 25.0f, 6.0f)
                horizontalLineTo(24.0f)
                verticalLineTo(7.0f)
                curveTo(24.0f, 7.283f, 23.904f, 7.521f, 23.712f, 7.712f)
                curveTo(23.521f, 7.904f, 23.283f, 8.0f, 23.0f, 8.0f)
                close()
            }
            path(fill = SolidColor(Color(0xFF44474E)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(19.0f, 2.0f)
                lineTo(15.0f, 7.0f)
                verticalLineTo(18.0f)
                lineTo(19.0f, 13.5f)
                verticalLineTo(2.0f)
                close()
                moveTo(22.0f, 9.0f)
                verticalLineTo(19.5f)
                curveTo(20.9f, 19.15f, 19.7f, 19.0f, 18.5f, 19.0f)
                curveTo(16.8f, 19.0f, 14.35f, 19.65f, 13.0f, 20.5f)
                verticalLineTo(7.0f)
                curveTo(11.55f, 5.9f, 9.45f, 5.5f, 7.5f, 5.5f)
                curveTo(5.55f, 5.5f, 3.45f, 5.9f, 2.0f, 7.0f)
                verticalLineTo(21.65f)
                curveTo(2.0f, 21.9f, 2.25f, 22.15f, 2.5f, 22.15f)
                curveTo(2.6f, 22.15f, 2.65f, 22.1f, 2.75f, 22.1f)
                curveTo(4.1f, 21.45f, 6.05f, 21.0f, 7.5f, 21.0f)
                curveTo(9.45f, 21.0f, 11.55f, 21.4f, 13.0f, 22.5f)
                curveTo(14.35f, 21.65f, 16.8f, 21.0f, 18.5f, 21.0f)
                curveTo(20.15f, 21.0f, 21.85f, 21.3f, 23.25f, 22.05f)
                curveTo(23.35f, 22.1f, 23.4f, 22.1f, 23.5f, 22.1f)
                curveTo(23.75f, 22.1f, 24.0f, 21.85f, 24.0f, 21.6f)
                verticalLineTo(10.0f)
                curveTo(23.4f, 9.55f, 22.75f, 9.25f, 22.0f, 9.0f)
                close()
                moveTo(11.0f, 19.41f)
                curveTo(9.75f, 19.09f, 8.5f, 19.0f, 7.5f, 19.0f)
                curveTo(6.44f, 19.0f, 5.18f, 19.19f, 4.0f, 19.5f)
                verticalLineTo(8.13f)
                curveTo(4.91f, 7.73f, 6.14f, 7.5f, 7.5f, 7.5f)
                curveTo(8.86f, 7.5f, 10.09f, 7.73f, 11.0f, 8.13f)
                verticalLineTo(19.41f)
                close()
            }
        }
        .build()
        return addBookOutlined!!
    }

private var addBookOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.AddBook, contentDescription = "")
    }
}
