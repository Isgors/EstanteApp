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

val EstanteIcons.Outlined.Website: ImageVector
    get() {
        if (websiteOutlined != null) {
            return websiteOutlined!!
        }
        websiteOutlined = Builder(name = "websiteOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(12.0f, 22.0f)
                    curveTo(10.633f, 22.0f, 9.342f, 21.737f, 8.125f, 21.212f)
                    curveTo(6.908f, 20.687f, 5.846f, 19.971f, 4.938f, 19.062f)
                    curveTo(4.029f, 18.154f, 3.313f, 17.092f, 2.788f, 15.875f)
                    curveTo(2.263f, 14.658f, 2.0f, 13.367f, 2.0f, 12.0f)
                    curveTo(2.0f, 10.617f, 2.263f, 9.321f, 2.788f, 8.113f)
                    curveTo(3.313f, 6.904f, 4.029f, 5.846f, 4.938f, 4.938f)
                    curveTo(5.846f, 4.029f, 6.908f, 3.312f, 8.125f, 2.787f)
                    curveTo(9.342f, 2.262f, 10.633f, 2.0f, 12.0f, 2.0f)
                    curveTo(13.383f, 2.0f, 14.679f, 2.262f, 15.887f, 2.787f)
                    curveTo(17.096f, 3.312f, 18.154f, 4.029f, 19.062f, 4.938f)
                    curveTo(19.971f, 5.846f, 20.687f, 6.904f, 21.212f, 8.113f)
                    curveTo(21.737f, 9.321f, 22.0f, 10.617f, 22.0f, 12.0f)
                    curveTo(22.0f, 13.367f, 21.737f, 14.658f, 21.212f, 15.875f)
                    curveTo(20.687f, 17.092f, 19.971f, 18.154f, 19.062f, 19.062f)
                    curveTo(18.154f, 19.971f, 17.096f, 20.687f, 15.887f, 21.212f)
                    curveTo(14.679f, 21.737f, 13.383f, 22.0f, 12.0f, 22.0f)
                    close()
                    moveTo(12.0f, 19.95f)
                    curveTo(12.433f, 19.35f, 12.808f, 18.725f, 13.125f, 18.075f)
                    curveTo(13.442f, 17.425f, 13.7f, 16.733f, 13.9f, 16.0f)
                    horizontalLineTo(10.1f)
                    curveTo(10.3f, 16.733f, 10.558f, 17.425f, 10.875f, 18.075f)
                    curveTo(11.192f, 18.725f, 11.567f, 19.35f, 12.0f, 19.95f)
                    close()
                    moveTo(9.4f, 19.55f)
                    curveTo(9.1f, 19.0f, 8.838f, 18.429f, 8.613f, 17.837f)
                    curveTo(8.388f, 17.246f, 8.2f, 16.633f, 8.05f, 16.0f)
                    horizontalLineTo(5.1f)
                    curveTo(5.583f, 16.833f, 6.187f, 17.558f, 6.912f, 18.175f)
                    curveTo(7.637f, 18.792f, 8.467f, 19.25f, 9.4f, 19.55f)
                    close()
                    moveTo(14.6f, 19.55f)
                    curveTo(15.533f, 19.25f, 16.362f, 18.792f, 17.087f, 18.175f)
                    curveTo(17.812f, 17.558f, 18.417f, 16.833f, 18.9f, 16.0f)
                    horizontalLineTo(15.95f)
                    curveTo(15.8f, 16.633f, 15.613f, 17.246f, 15.388f, 17.837f)
                    curveTo(15.163f, 18.429f, 14.9f, 19.0f, 14.6f, 19.55f)
                    close()
                    moveTo(4.25f, 14.0f)
                    horizontalLineTo(7.65f)
                    curveTo(7.6f, 13.667f, 7.562f, 13.337f, 7.537f, 13.012f)
                    curveTo(7.512f, 12.687f, 7.5f, 12.35f, 7.5f, 12.0f)
                    curveTo(7.5f, 11.65f, 7.512f, 11.313f, 7.537f, 10.988f)
                    curveTo(7.562f, 10.663f, 7.6f, 10.333f, 7.65f, 10.0f)
                    horizontalLineTo(4.25f)
                    curveTo(4.167f, 10.333f, 4.104f, 10.663f, 4.062f, 10.988f)
                    curveTo(4.021f, 11.313f, 4.0f, 11.65f, 4.0f, 12.0f)
                    curveTo(4.0f, 12.35f, 4.021f, 12.687f, 4.062f, 13.012f)
                    curveTo(4.104f, 13.337f, 4.167f, 13.667f, 4.25f, 14.0f)
                    close()
                    moveTo(9.65f, 14.0f)
                    horizontalLineTo(14.35f)
                    curveTo(14.4f, 13.667f, 14.438f, 13.337f, 14.463f, 13.012f)
                    curveTo(14.488f, 12.687f, 14.5f, 12.35f, 14.5f, 12.0f)
                    curveTo(14.5f, 11.65f, 14.488f, 11.313f, 14.463f, 10.988f)
                    curveTo(14.438f, 10.663f, 14.4f, 10.333f, 14.35f, 10.0f)
                    horizontalLineTo(9.65f)
                    curveTo(9.6f, 10.333f, 9.563f, 10.663f, 9.538f, 10.988f)
                    curveTo(9.513f, 11.313f, 9.5f, 11.65f, 9.5f, 12.0f)
                    curveTo(9.5f, 12.35f, 9.513f, 12.687f, 9.538f, 13.012f)
                    curveTo(9.563f, 13.337f, 9.6f, 13.667f, 9.65f, 14.0f)
                    close()
                    moveTo(16.35f, 14.0f)
                    horizontalLineTo(19.75f)
                    curveTo(19.833f, 13.667f, 19.896f, 13.337f, 19.938f, 13.012f)
                    curveTo(19.979f, 12.687f, 20.0f, 12.35f, 20.0f, 12.0f)
                    curveTo(20.0f, 11.65f, 19.979f, 11.313f, 19.938f, 10.988f)
                    curveTo(19.896f, 10.663f, 19.833f, 10.333f, 19.75f, 10.0f)
                    horizontalLineTo(16.35f)
                    curveTo(16.4f, 10.333f, 16.437f, 10.663f, 16.462f, 10.988f)
                    curveTo(16.487f, 11.313f, 16.5f, 11.65f, 16.5f, 12.0f)
                    curveTo(16.5f, 12.35f, 16.487f, 12.687f, 16.462f, 13.012f)
                    curveTo(16.437f, 13.337f, 16.4f, 13.667f, 16.35f, 14.0f)
                    close()
                    moveTo(15.95f, 8.0f)
                    horizontalLineTo(18.9f)
                    curveTo(18.417f, 7.167f, 17.812f, 6.442f, 17.087f, 5.825f)
                    curveTo(16.362f, 5.208f, 15.533f, 4.75f, 14.6f, 4.45f)
                    curveTo(14.9f, 5.0f, 15.163f, 5.571f, 15.388f, 6.162f)
                    curveTo(15.613f, 6.754f, 15.8f, 7.367f, 15.95f, 8.0f)
                    close()
                    moveTo(10.1f, 8.0f)
                    horizontalLineTo(13.9f)
                    curveTo(13.7f, 7.267f, 13.442f, 6.575f, 13.125f, 5.925f)
                    curveTo(12.808f, 5.275f, 12.433f, 4.65f, 12.0f, 4.05f)
                    curveTo(11.567f, 4.65f, 11.192f, 5.275f, 10.875f, 5.925f)
                    curveTo(10.558f, 6.575f, 10.3f, 7.267f, 10.1f, 8.0f)
                    close()
                    moveTo(5.1f, 8.0f)
                    horizontalLineTo(8.05f)
                    curveTo(8.2f, 7.367f, 8.388f, 6.754f, 8.613f, 6.162f)
                    curveTo(8.838f, 5.571f, 9.1f, 5.0f, 9.4f, 4.45f)
                    curveTo(8.467f, 4.75f, 7.637f, 5.208f, 6.912f, 5.825f)
                    curveTo(6.187f, 6.442f, 5.583f, 7.167f, 5.1f, 8.0f)
                    close()
                }
            }
        }
        .build()
        return websiteOutlined!!
    }

private var websiteOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Website, contentDescription = "")
    }
}
