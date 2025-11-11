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

val EstanteIcons.Outlined.Settings: ImageVector
    get() {
        if (settingsOutlined != null) {
            return settingsOutlined!!
        }
        settingsOutlined = Builder(name = "settingsOutlined", defaultWidth = 24.0.dp, defaultHeight
                = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(13.875f, 22.0f)
                    horizontalLineTo(10.125f)
                    curveTo(9.875f, 22.0f, 9.658f, 21.917f, 9.475f, 21.75f)
                    curveTo(9.292f, 21.583f, 9.183f, 21.375f, 9.15f, 21.125f)
                    lineTo(8.85f, 18.8f)
                    curveTo(8.633f, 18.717f, 8.429f, 18.617f, 8.238f, 18.5f)
                    curveTo(8.046f, 18.383f, 7.858f, 18.258f, 7.675f, 18.125f)
                    lineTo(5.5f, 19.025f)
                    curveTo(5.267f, 19.108f, 5.033f, 19.117f, 4.8f, 19.05f)
                    curveTo(4.567f, 18.983f, 4.383f, 18.842f, 4.25f, 18.625f)
                    lineTo(2.4f, 15.4f)
                    curveTo(2.267f, 15.183f, 2.225f, 14.95f, 2.275f, 14.7f)
                    curveTo(2.325f, 14.45f, 2.45f, 14.25f, 2.65f, 14.1f)
                    lineTo(4.525f, 12.675f)
                    curveTo(4.508f, 12.558f, 4.5f, 12.446f, 4.5f, 12.337f)
                    verticalLineTo(11.662f)
                    curveTo(4.5f, 11.554f, 4.508f, 11.442f, 4.525f, 11.325f)
                    lineTo(2.65f, 9.9f)
                    curveTo(2.45f, 9.75f, 2.325f, 9.55f, 2.275f, 9.3f)
                    curveTo(2.225f, 9.05f, 2.267f, 8.817f, 2.4f, 8.6f)
                    lineTo(4.25f, 5.375f)
                    curveTo(4.367f, 5.142f, 4.546f, 4.996f, 4.787f, 4.937f)
                    curveTo(5.029f, 4.879f, 5.267f, 4.892f, 5.5f, 4.975f)
                    lineTo(7.675f, 5.875f)
                    curveTo(7.858f, 5.742f, 8.05f, 5.617f, 8.25f, 5.5f)
                    curveTo(8.45f, 5.383f, 8.65f, 5.283f, 8.85f, 5.2f)
                    lineTo(9.15f, 2.875f)
                    curveTo(9.183f, 2.625f, 9.292f, 2.417f, 9.475f, 2.25f)
                    curveTo(9.658f, 2.083f, 9.875f, 2.0f, 10.125f, 2.0f)
                    horizontalLineTo(13.875f)
                    curveTo(14.125f, 2.0f, 14.342f, 2.083f, 14.525f, 2.25f)
                    curveTo(14.708f, 2.417f, 14.816f, 2.625f, 14.85f, 2.875f)
                    lineTo(15.15f, 5.2f)
                    curveTo(15.366f, 5.283f, 15.571f, 5.383f, 15.763f, 5.5f)
                    curveTo(15.954f, 5.617f, 16.142f, 5.742f, 16.325f, 5.875f)
                    lineTo(18.5f, 4.975f)
                    curveTo(18.733f, 4.892f, 18.966f, 4.883f, 19.2f, 4.95f)
                    curveTo(19.433f, 5.017f, 19.617f, 5.158f, 19.75f, 5.375f)
                    lineTo(21.6f, 8.6f)
                    curveTo(21.733f, 8.817f, 21.775f, 9.05f, 21.725f, 9.3f)
                    curveTo(21.675f, 9.55f, 21.55f, 9.75f, 21.35f, 9.9f)
                    lineTo(19.475f, 11.325f)
                    curveTo(19.492f, 11.442f, 19.5f, 11.554f, 19.5f, 11.662f)
                    verticalLineTo(12.337f)
                    curveTo(19.5f, 12.446f, 19.483f, 12.558f, 19.45f, 12.675f)
                    lineTo(21.325f, 14.1f)
                    curveTo(21.525f, 14.25f, 21.65f, 14.45f, 21.7f, 14.7f)
                    curveTo(21.75f, 14.95f, 21.708f, 15.183f, 21.575f, 15.4f)
                    lineTo(19.725f, 18.6f)
                    curveTo(19.591f, 18.817f, 19.404f, 18.963f, 19.163f, 19.038f)
                    curveTo(18.921f, 19.113f, 18.683f, 19.108f, 18.45f, 19.025f)
                    lineTo(16.325f, 18.125f)
                    curveTo(16.142f, 18.258f, 15.95f, 18.383f, 15.75f, 18.5f)
                    curveTo(15.55f, 18.617f, 15.35f, 18.717f, 15.15f, 18.8f)
                    lineTo(14.85f, 21.125f)
                    curveTo(14.816f, 21.375f, 14.708f, 21.583f, 14.525f, 21.75f)
                    curveTo(14.342f, 21.917f, 14.125f, 22.0f, 13.875f, 22.0f)
                    close()
                    moveTo(12.05f, 15.5f)
                    curveTo(13.017f, 15.5f, 13.842f, 15.158f, 14.525f, 14.475f)
                    curveTo(15.208f, 13.792f, 15.55f, 12.967f, 15.55f, 12.0f)
                    curveTo(15.55f, 11.033f, 15.208f, 10.208f, 14.525f, 9.525f)
                    curveTo(13.842f, 8.842f, 13.017f, 8.5f, 12.05f, 8.5f)
                    curveTo(11.066f, 8.5f, 10.237f, 8.842f, 9.562f, 9.525f)
                    curveTo(8.887f, 10.208f, 8.55f, 11.033f, 8.55f, 12.0f)
                    curveTo(8.55f, 12.967f, 8.887f, 13.792f, 9.562f, 14.475f)
                    curveTo(10.237f, 15.158f, 11.066f, 15.5f, 12.05f, 15.5f)
                    close()
                    moveTo(12.05f, 13.5f)
                    curveTo(11.633f, 13.5f, 11.279f, 13.354f, 10.988f, 13.062f)
                    curveTo(10.696f, 12.771f, 10.55f, 12.417f, 10.55f, 12.0f)
                    curveTo(10.55f, 11.583f, 10.696f, 11.229f, 10.988f, 10.938f)
                    curveTo(11.279f, 10.646f, 11.633f, 10.5f, 12.05f, 10.5f)
                    curveTo(12.467f, 10.5f, 12.821f, 10.646f, 13.113f, 10.938f)
                    curveTo(13.404f, 11.229f, 13.55f, 11.583f, 13.55f, 12.0f)
                    curveTo(13.55f, 12.417f, 13.404f, 12.771f, 13.113f, 13.062f)
                    curveTo(12.821f, 13.354f, 12.467f, 13.5f, 12.05f, 13.5f)
                    close()
                    moveTo(11.0f, 20.0f)
                    horizontalLineTo(12.975f)
                    lineTo(13.325f, 17.35f)
                    curveTo(13.842f, 17.217f, 14.321f, 17.021f, 14.763f, 16.762f)
                    curveTo(15.204f, 16.504f, 15.608f, 16.192f, 15.975f, 15.825f)
                    lineTo(18.45f, 16.85f)
                    lineTo(19.425f, 15.15f)
                    lineTo(17.275f, 13.525f)
                    curveTo(17.358f, 13.292f, 17.417f, 13.046f, 17.45f, 12.787f)
                    curveTo(17.483f, 12.529f, 17.5f, 12.267f, 17.5f, 12.0f)
                    curveTo(17.5f, 11.733f, 17.483f, 11.471f, 17.45f, 11.212f)
                    curveTo(17.417f, 10.954f, 17.358f, 10.708f, 17.275f, 10.475f)
                    lineTo(19.425f, 8.85f)
                    lineTo(18.45f, 7.15f)
                    lineTo(15.975f, 8.2f)
                    curveTo(15.608f, 7.817f, 15.204f, 7.496f, 14.763f, 7.237f)
                    curveTo(14.321f, 6.979f, 13.842f, 6.783f, 13.325f, 6.65f)
                    lineTo(13.0f, 4.0f)
                    horizontalLineTo(11.025f)
                    lineTo(10.675f, 6.65f)
                    curveTo(10.158f, 6.783f, 9.679f, 6.979f, 9.238f, 7.237f)
                    curveTo(8.796f, 7.496f, 8.392f, 7.808f, 8.025f, 8.175f)
                    lineTo(5.55f, 7.15f)
                    lineTo(4.575f, 8.85f)
                    lineTo(6.725f, 10.45f)
                    curveTo(6.642f, 10.7f, 6.583f, 10.95f, 6.55f, 11.2f)
                    curveTo(6.517f, 11.45f, 6.5f, 11.717f, 6.5f, 12.0f)
                    curveTo(6.5f, 12.267f, 6.517f, 12.525f, 6.55f, 12.775f)
                    curveTo(6.583f, 13.025f, 6.642f, 13.275f, 6.725f, 13.525f)
                    lineTo(4.575f, 15.15f)
                    lineTo(5.55f, 16.85f)
                    lineTo(8.025f, 15.8f)
                    curveTo(8.392f, 16.183f, 8.796f, 16.504f, 9.238f, 16.762f)
                    curveTo(9.679f, 17.021f, 10.158f, 17.217f, 10.675f, 17.35f)
                    lineTo(11.0f, 20.0f)
                    close()
                }
            }
        }
        .build()
        return settingsOutlined!!
    }

private var settingsOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Settings, contentDescription = "")
    }
}
