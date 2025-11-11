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

val EstanteIcons.Outlined.Notifications: ImageVector
    get() {
        if (notificationsOutlined != null) {
            return notificationsOutlined!!
        }
        notificationsOutlined = Builder(name = "notificationsOutlined", defaultWidth = 24.0.dp,
                defaultHeight = 24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(5.0f, 19.0f)
                    curveTo(4.717f, 19.0f, 4.479f, 18.904f, 4.287f, 18.712f)
                    curveTo(4.096f, 18.521f, 4.0f, 18.283f, 4.0f, 18.0f)
                    curveTo(4.0f, 17.717f, 4.096f, 17.479f, 4.287f, 17.288f)
                    curveTo(4.479f, 17.096f, 4.717f, 17.0f, 5.0f, 17.0f)
                    horizontalLineTo(6.0f)
                    verticalLineTo(10.0f)
                    curveTo(6.0f, 8.617f, 6.417f, 7.387f, 7.25f, 6.312f)
                    curveTo(8.083f, 5.237f, 9.167f, 4.533f, 10.5f, 4.2f)
                    verticalLineTo(3.5f)
                    curveTo(10.5f, 3.083f, 10.646f, 2.729f, 10.938f, 2.438f)
                    curveTo(11.229f, 2.146f, 11.583f, 2.0f, 12.0f, 2.0f)
                    curveTo(12.417f, 2.0f, 12.771f, 2.146f, 13.062f, 2.438f)
                    curveTo(13.354f, 2.729f, 13.5f, 3.083f, 13.5f, 3.5f)
                    verticalLineTo(4.2f)
                    curveTo(14.833f, 4.533f, 15.917f, 5.237f, 16.75f, 6.312f)
                    curveTo(17.583f, 7.387f, 18.0f, 8.617f, 18.0f, 10.0f)
                    verticalLineTo(17.0f)
                    horizontalLineTo(19.0f)
                    curveTo(19.283f, 17.0f, 19.521f, 17.096f, 19.712f, 17.288f)
                    curveTo(19.904f, 17.479f, 20.0f, 17.717f, 20.0f, 18.0f)
                    curveTo(20.0f, 18.283f, 19.904f, 18.521f, 19.712f, 18.712f)
                    curveTo(19.521f, 18.904f, 19.283f, 19.0f, 19.0f, 19.0f)
                    horizontalLineTo(5.0f)
                    close()
                    moveTo(12.0f, 22.0f)
                    curveTo(11.45f, 22.0f, 10.979f, 21.804f, 10.588f, 21.413f)
                    curveTo(10.196f, 21.021f, 10.0f, 20.55f, 10.0f, 20.0f)
                    horizontalLineTo(14.0f)
                    curveTo(14.0f, 20.55f, 13.804f, 21.021f, 13.413f, 21.413f)
                    curveTo(13.021f, 21.804f, 12.55f, 22.0f, 12.0f, 22.0f)
                    close()
                    moveTo(8.0f, 17.0f)
                    horizontalLineTo(16.0f)
                    verticalLineTo(10.0f)
                    curveTo(16.0f, 8.9f, 15.608f, 7.958f, 14.825f, 7.175f)
                    curveTo(14.042f, 6.392f, 13.1f, 6.0f, 12.0f, 6.0f)
                    curveTo(10.9f, 6.0f, 9.958f, 6.392f, 9.175f, 7.175f)
                    curveTo(8.392f, 7.958f, 8.0f, 8.9f, 8.0f, 10.0f)
                    verticalLineTo(17.0f)
                    close()
                }
            }
        }
        .build()
        return notificationsOutlined!!
    }

private var notificationsOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Notifications, contentDescription = "")
    }
}
