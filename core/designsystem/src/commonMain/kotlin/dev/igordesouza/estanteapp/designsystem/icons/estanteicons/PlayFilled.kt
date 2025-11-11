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

val EstanteIcons.Filled.Play: ImageVector
    get() {
        if (playFilled != null) {
            return playFilled!!
        }
        playFilled = Builder(name = "playFilled", defaultWidth = 24.0.dp, defaultHeight = 24.0.dp,
                viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF1C1B1F)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(9.525f, 18.025f)
                    curveTo(9.192f, 18.242f, 8.854f, 18.254f, 8.512f, 18.062f)
                    curveTo(8.171f, 17.871f, 8.0f, 17.575f, 8.0f, 17.175f)
                    verticalLineTo(6.825f)
                    curveTo(8.0f, 6.425f, 8.171f, 6.129f, 8.512f, 5.937f)
                    curveTo(8.854f, 5.746f, 9.192f, 5.758f, 9.525f, 5.975f)
                    lineTo(17.675f, 11.15f)
                    curveTo(17.975f, 11.35f, 18.125f, 11.633f, 18.125f, 12.0f)
                    curveTo(18.125f, 12.367f, 17.975f, 12.65f, 17.675f, 12.85f)
                    lineTo(9.525f, 18.025f)
                    close()
                }
            }
        }
        .build()
        return playFilled!!
    }

private var playFilled: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Filled.Play, contentDescription = "")
    }
}
