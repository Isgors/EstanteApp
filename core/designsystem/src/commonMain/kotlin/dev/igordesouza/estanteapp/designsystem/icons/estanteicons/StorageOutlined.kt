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

val EstanteIcons.Outlined.Storage: ImageVector
    get() {
        if (storageOutlined != null) {
            return storageOutlined!!
        }
        storageOutlined = Builder(name = "storageOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(6.5f, 20.0f)
                    curveTo(4.983f, 20.0f, 3.688f, 19.475f, 2.613f, 18.425f)
                    curveTo(1.538f, 17.375f, 1.0f, 16.092f, 1.0f, 14.575f)
                    curveTo(1.0f, 13.275f, 1.392f, 12.117f, 2.175f, 11.1f)
                    curveTo(2.958f, 10.083f, 3.983f, 9.433f, 5.25f, 9.15f)
                    curveTo(5.667f, 7.617f, 6.5f, 6.375f, 7.75f, 5.425f)
                    curveTo(9.0f, 4.475f, 10.417f, 4.0f, 12.0f, 4.0f)
                    curveTo(13.95f, 4.0f, 15.604f, 4.679f, 16.962f, 6.037f)
                    curveTo(18.321f, 7.396f, 19.0f, 9.05f, 19.0f, 11.0f)
                    curveTo(20.15f, 11.133f, 21.104f, 11.629f, 21.863f, 12.487f)
                    curveTo(22.621f, 13.346f, 23.0f, 14.35f, 23.0f, 15.5f)
                    curveTo(23.0f, 16.75f, 22.563f, 17.813f, 21.688f, 18.688f)
                    curveTo(20.813f, 19.563f, 19.75f, 20.0f, 18.5f, 20.0f)
                    horizontalLineTo(6.5f)
                    close()
                    moveTo(6.5f, 18.0f)
                    horizontalLineTo(18.5f)
                    curveTo(19.2f, 18.0f, 19.792f, 17.758f, 20.275f, 17.275f)
                    curveTo(20.758f, 16.792f, 21.0f, 16.2f, 21.0f, 15.5f)
                    curveTo(21.0f, 14.8f, 20.758f, 14.208f, 20.275f, 13.725f)
                    curveTo(19.792f, 13.242f, 19.2f, 13.0f, 18.5f, 13.0f)
                    horizontalLineTo(17.0f)
                    verticalLineTo(11.0f)
                    curveTo(17.0f, 9.617f, 16.513f, 8.437f, 15.538f, 7.462f)
                    curveTo(14.563f, 6.487f, 13.383f, 6.0f, 12.0f, 6.0f)
                    curveTo(10.617f, 6.0f, 9.438f, 6.487f, 8.463f, 7.462f)
                    curveTo(7.488f, 8.437f, 7.0f, 9.617f, 7.0f, 11.0f)
                    horizontalLineTo(6.5f)
                    curveTo(5.533f, 11.0f, 4.708f, 11.342f, 4.025f, 12.025f)
                    curveTo(3.342f, 12.708f, 3.0f, 13.533f, 3.0f, 14.5f)
                    curveTo(3.0f, 15.467f, 3.342f, 16.292f, 4.025f, 16.975f)
                    curveTo(4.708f, 17.658f, 5.533f, 18.0f, 6.5f, 18.0f)
                    close()
                }
            }
        }
        .build()
        return storageOutlined!!
    }

private var storageOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Storage, contentDescription = "")
    }
}
