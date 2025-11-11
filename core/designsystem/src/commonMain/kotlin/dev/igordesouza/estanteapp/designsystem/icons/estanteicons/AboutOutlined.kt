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

internal val EstanteIcons.Outlined.About: ImageVector
    get() {
        if (aboutOutlined != null) {
            return aboutOutlined!!
        }
        aboutOutlined = Builder(name = "aboutOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(11.95f, 18.0f)
                    curveTo(12.3f, 18.0f, 12.596f, 17.879f, 12.838f, 17.637f)
                    curveTo(13.079f, 17.396f, 13.2f, 17.1f, 13.2f, 16.75f)
                    curveTo(13.2f, 16.4f, 13.079f, 16.104f, 12.838f, 15.863f)
                    curveTo(12.596f, 15.621f, 12.3f, 15.5f, 11.95f, 15.5f)
                    curveTo(11.6f, 15.5f, 11.304f, 15.621f, 11.062f, 15.863f)
                    curveTo(10.821f, 16.104f, 10.7f, 16.4f, 10.7f, 16.75f)
                    curveTo(10.7f, 17.1f, 10.821f, 17.396f, 11.062f, 17.637f)
                    curveTo(11.304f, 17.879f, 11.6f, 18.0f, 11.95f, 18.0f)
                    close()
                    moveTo(12.1f, 7.7f)
                    curveTo(12.567f, 7.7f, 12.942f, 7.829f, 13.225f, 8.087f)
                    curveTo(13.508f, 8.346f, 13.65f, 8.683f, 13.65f, 9.1f)
                    curveTo(13.65f, 9.383f, 13.554f, 9.671f, 13.363f, 9.962f)
                    curveTo(13.171f, 10.254f, 12.9f, 10.558f, 12.55f, 10.875f)
                    curveTo(12.05f, 11.308f, 11.683f, 11.725f, 11.45f, 12.125f)
                    curveTo(11.217f, 12.525f, 11.1f, 12.925f, 11.1f, 13.325f)
                    curveTo(11.1f, 13.558f, 11.188f, 13.754f, 11.363f, 13.912f)
                    curveTo(11.538f, 14.071f, 11.742f, 14.15f, 11.975f, 14.15f)
                    curveTo(12.208f, 14.15f, 12.417f, 14.067f, 12.6f, 13.9f)
                    curveTo(12.783f, 13.733f, 12.9f, 13.525f, 12.95f, 13.275f)
                    curveTo(13.0f, 12.992f, 13.113f, 12.729f, 13.288f, 12.488f)
                    curveTo(13.463f, 12.246f, 13.75f, 11.933f, 14.15f, 11.55f)
                    curveTo(14.667f, 11.067f, 15.029f, 10.625f, 15.238f, 10.225f)
                    curveTo(15.446f, 9.825f, 15.55f, 9.383f, 15.55f, 8.9f)
                    curveTo(15.55f, 8.05f, 15.229f, 7.354f, 14.588f, 6.812f)
                    curveTo(13.946f, 6.271f, 13.117f, 6.0f, 12.1f, 6.0f)
                    curveTo(11.4f, 6.0f, 10.779f, 6.133f, 10.238f, 6.4f)
                    curveTo(9.696f, 6.667f, 9.275f, 7.075f, 8.975f, 7.625f)
                    curveTo(8.858f, 7.842f, 8.817f, 8.054f, 8.85f, 8.262f)
                    curveTo(8.883f, 8.471f, 9.0f, 8.642f, 9.2f, 8.775f)
                    curveTo(9.417f, 8.908f, 9.654f, 8.95f, 9.913f, 8.9f)
                    curveTo(10.171f, 8.85f, 10.383f, 8.708f, 10.55f, 8.475f)
                    curveTo(10.733f, 8.225f, 10.954f, 8.033f, 11.213f, 7.9f)
                    curveTo(11.471f, 7.767f, 11.767f, 7.7f, 12.1f, 7.7f)
                    close()
                    moveTo(12.0f, 22.0f)
                    curveTo(10.633f, 22.0f, 9.342f, 21.737f, 8.125f, 21.212f)
                    curveTo(6.908f, 20.687f, 5.846f, 19.975f, 4.938f, 19.075f)
                    curveTo(4.029f, 18.175f, 3.313f, 17.117f, 2.788f, 15.9f)
                    curveTo(2.263f, 14.683f, 2.0f, 13.383f, 2.0f, 12.0f)
                    curveTo(2.0f, 10.617f, 2.263f, 9.317f, 2.788f, 8.1f)
                    curveTo(3.313f, 6.883f, 4.029f, 5.825f, 4.938f, 4.925f)
                    curveTo(5.846f, 4.025f, 6.908f, 3.312f, 8.125f, 2.787f)
                    curveTo(9.342f, 2.262f, 10.633f, 2.0f, 12.0f, 2.0f)
                    curveTo(13.4f, 2.0f, 14.708f, 2.262f, 15.925f, 2.787f)
                    curveTo(17.142f, 3.312f, 18.2f, 4.025f, 19.1f, 4.925f)
                    curveTo(20.0f, 5.825f, 20.708f, 6.883f, 21.225f, 8.1f)
                    curveTo(21.742f, 9.317f, 22.0f, 10.617f, 22.0f, 12.0f)
                    curveTo(22.0f, 13.383f, 21.742f, 14.683f, 21.225f, 15.9f)
                    curveTo(20.708f, 17.117f, 20.0f, 18.175f, 19.1f, 19.075f)
                    curveTo(18.2f, 19.975f, 17.142f, 20.687f, 15.925f, 21.212f)
                    curveTo(14.708f, 21.737f, 13.4f, 22.0f, 12.0f, 22.0f)
                    close()
                    moveTo(12.0f, 20.0f)
                    curveTo(14.233f, 20.0f, 16.125f, 19.221f, 17.675f, 17.663f)
                    curveTo(19.225f, 16.104f, 20.0f, 14.217f, 20.0f, 12.0f)
                    curveTo(20.0f, 9.783f, 19.225f, 7.896f, 17.675f, 6.337f)
                    curveTo(16.125f, 4.779f, 14.233f, 4.0f, 12.0f, 4.0f)
                    curveTo(9.817f, 4.0f, 7.937f, 4.779f, 6.362f, 6.337f)
                    curveTo(4.787f, 7.896f, 4.0f, 9.783f, 4.0f, 12.0f)
                    curveTo(4.0f, 14.217f, 4.787f, 16.104f, 6.362f, 17.663f)
                    curveTo(7.937f, 19.221f, 9.817f, 20.0f, 12.0f, 20.0f)
                    close()
                }
            }
        }
        .build()
        return aboutOutlined!!
    }

private var aboutOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.About, contentDescription = "")
    }
}
