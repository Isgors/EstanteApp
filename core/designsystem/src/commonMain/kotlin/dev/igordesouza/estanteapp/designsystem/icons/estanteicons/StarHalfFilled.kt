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

val EstanteIcons.Filled.StarHalf: ImageVector
    get() {
        if (starHalfFilled != null) {
            return starHalfFilled!!
        }
        starHalfFilled = Builder(name = "starHalfFilled", defaultWidth = 20.0.dp, defaultHeight = 19.0.dp,
                viewportWidth = 20.0f, viewportHeight = 19.0f).apply {
            path(fill = SolidColor(Color(0xFF44474E)), stroke = null, strokeLineWidth = 0.0f,
                    strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                    pathFillType = NonZero) {
                moveTo(10.0f, 13.39f)
                verticalLineTo(12.5f)
                verticalLineTo(11.38f)
                verticalLineTo(10.0f)
                verticalLineTo(8.5f)
                verticalLineTo(4.09f)
                lineTo(11.71f, 8.13f)
                lineTo(16.09f, 8.5f)
                lineTo(12.77f, 11.38f)
                lineTo(13.76f, 15.66f)
                moveTo(20.0f, 7.24f)
                lineTo(12.81f, 6.63f)
                lineTo(10.0f, 0.0f)
                lineTo(7.19f, 6.63f)
                lineTo(0.0f, 7.24f)
                lineTo(5.45f, 11.97f)
                lineTo(3.82f, 19.0f)
                lineTo(10.0f, 15.27f)
                lineTo(16.18f, 19.0f)
                lineTo(14.54f, 11.97f)
                lineTo(20.0f, 7.24f)
                close()
            }
        }
        .build()
        return starHalfFilled!!
    }

private var starHalfFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Filled.StarHalf, contentDescription = "")
    }
}
