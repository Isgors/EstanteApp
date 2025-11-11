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

val EstanteIcons.Outlined.Appearance: ImageVector
    get() {
        if (appearanceOutlined != null) {
            return appearanceOutlined!!
        }
        appearanceOutlined = Builder(name = "appearanceOutlined", defaultWidth = 24.0.dp,
                defaultHeight = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 21.0f)
                    curveTo(9.483f, 21.0f, 7.354f, 20.129f, 5.612f, 18.387f)
                    curveTo(3.871f, 16.646f, 3.0f, 14.517f, 3.0f, 12.0f)
                    curveTo(3.0f, 9.7f, 3.75f, 7.704f, 5.25f, 6.012f)
                    curveTo(6.75f, 4.321f, 8.667f, 3.333f, 11.0f, 3.05f)
                    curveTo(11.417f, 3.0f, 11.742f, 3.15f, 11.975f, 3.5f)
                    curveTo(12.208f, 3.85f, 12.2f, 4.217f, 11.95f, 4.6f)
                    curveTo(11.667f, 5.033f, 11.454f, 5.492f, 11.312f, 5.975f)
                    curveTo(11.171f, 6.458f, 11.1f, 6.967f, 11.1f, 7.5f)
                    curveTo(11.1f, 9.0f, 11.625f, 10.275f, 12.675f, 11.325f)
                    curveTo(13.725f, 12.375f, 15.0f, 12.9f, 16.5f, 12.9f)
                    curveTo(17.017f, 12.9f, 17.529f, 12.825f, 18.038f, 12.675f)
                    curveTo(18.546f, 12.525f, 19.0f, 12.317f, 19.4f, 12.05f)
                    curveTo(19.75f, 11.817f, 20.108f, 11.804f, 20.475f, 12.012f)
                    curveTo(20.842f, 12.221f, 21.0f, 12.55f, 20.95f, 13.0f)
                    curveTo(20.717f, 15.3f, 19.738f, 17.208f, 18.013f, 18.725f)
                    curveTo(16.288f, 20.242f, 14.283f, 21.0f, 12.0f, 21.0f)
                    close()
                    moveTo(12.0f, 19.0f)
                    curveTo(13.467f, 19.0f, 14.783f, 18.596f, 15.95f, 17.788f)
                    curveTo(17.117f, 16.979f, 17.967f, 15.925f, 18.5f, 14.625f)
                    curveTo(18.167f, 14.708f, 17.833f, 14.775f, 17.5f, 14.825f)
                    curveTo(17.167f, 14.875f, 16.833f, 14.9f, 16.5f, 14.9f)
                    curveTo(14.45f, 14.9f, 12.704f, 14.179f, 11.262f, 12.738f)
                    curveTo(9.821f, 11.296f, 9.1f, 9.55f, 9.1f, 7.5f)
                    curveTo(9.1f, 7.167f, 9.125f, 6.833f, 9.175f, 6.5f)
                    curveTo(9.225f, 6.167f, 9.292f, 5.833f, 9.375f, 5.5f)
                    curveTo(8.075f, 6.033f, 7.021f, 6.883f, 6.213f, 8.05f)
                    curveTo(5.404f, 9.217f, 5.0f, 10.533f, 5.0f, 12.0f)
                    curveTo(5.0f, 13.933f, 5.683f, 15.583f, 7.05f, 16.95f)
                    curveTo(8.417f, 18.317f, 10.067f, 19.0f, 12.0f, 19.0f)
                    close()
                }
            }
        }
        .build()
        return appearanceOutlined!!
    }

private var appearanceOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Appearance, contentDescription = "")
    }
}
