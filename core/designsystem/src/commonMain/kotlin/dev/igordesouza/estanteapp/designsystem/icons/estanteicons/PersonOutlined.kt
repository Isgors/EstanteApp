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

val EstanteIcons.Outlined.Person: ImageVector
    get() {
        if (personOutlined != null) {
            return personOutlined!!
        }
        personOutlined = Builder(name = "personOutlined", defaultWidth = 24.0.dp, defaultHeight =
                24.0.dp, viewportWidth = 24.0f, viewportHeight = 24.0f).apply {
            group {
                path(fill = SolidColor(Color(0xFF000000)), stroke = null, strokeLineWidth = 0.0f,
                        strokeLineCap = Butt, strokeLineJoin = Miter, strokeLineMiter = 4.0f,
                        pathFillType = NonZero) {
                    moveTo(5.0f, 20.0f)
                    curveTo(4.717f, 20.0f, 4.479f, 19.904f, 4.288f, 19.712f)
                    curveTo(4.096f, 19.521f, 4.0f, 19.283f, 4.0f, 19.0f)
                    verticalLineTo(17.2f)
                    curveTo(4.0f, 16.633f, 4.146f, 16.112f, 4.438f, 15.637f)
                    curveTo(4.729f, 15.162f, 5.117f, 14.8f, 5.6f, 14.55f)
                    curveTo(6.633f, 14.033f, 7.683f, 13.646f, 8.75f, 13.387f)
                    curveTo(9.817f, 13.129f, 10.9f, 13.0f, 12.0f, 13.0f)
                    curveTo(13.1f, 13.0f, 14.183f, 13.129f, 15.25f, 13.387f)
                    curveTo(16.317f, 13.646f, 17.367f, 14.033f, 18.4f, 14.55f)
                    curveTo(18.883f, 14.8f, 19.271f, 15.162f, 19.562f, 15.637f)
                    curveTo(19.854f, 16.112f, 20.0f, 16.633f, 20.0f, 17.2f)
                    verticalLineTo(19.0f)
                    curveTo(20.0f, 19.283f, 19.904f, 19.521f, 19.712f, 19.712f)
                    curveTo(19.521f, 19.904f, 19.283f, 20.0f, 19.0f, 20.0f)
                    horizontalLineTo(5.0f)
                    close()
                    moveTo(12.0f, 12.0f)
                    curveTo(10.9f, 12.0f, 9.958f, 11.608f, 9.175f, 10.825f)
                    curveTo(8.392f, 10.042f, 8.0f, 9.1f, 8.0f, 8.0f)
                    curveTo(8.0f, 6.9f, 8.392f, 5.958f, 9.175f, 5.175f)
                    curveTo(9.958f, 4.392f, 10.9f, 4.0f, 12.0f, 4.0f)
                    curveTo(13.1f, 4.0f, 14.042f, 4.392f, 14.825f, 5.175f)
                    curveTo(15.608f, 5.958f, 16.0f, 6.9f, 16.0f, 8.0f)
                    curveTo(16.0f, 9.1f, 15.608f, 10.042f, 14.825f, 10.825f)
                    curveTo(14.042f, 11.608f, 13.1f, 12.0f, 12.0f, 12.0f)
                    close()
                    moveTo(6.0f, 18.0f)
                    horizontalLineTo(18.0f)
                    verticalLineTo(17.2f)
                    curveTo(18.0f, 17.017f, 17.954f, 16.85f, 17.863f, 16.7f)
                    curveTo(17.771f, 16.55f, 17.65f, 16.433f, 17.5f, 16.35f)
                    curveTo(16.6f, 15.9f, 15.692f, 15.562f, 14.775f, 15.337f)
                    curveTo(13.858f, 15.112f, 12.933f, 15.0f, 12.0f, 15.0f)
                    curveTo(11.067f, 15.0f, 10.142f, 15.112f, 9.225f, 15.337f)
                    curveTo(8.308f, 15.562f, 7.4f, 15.9f, 6.5f, 16.35f)
                    curveTo(6.35f, 16.433f, 6.229f, 16.55f, 6.138f, 16.7f)
                    curveTo(6.046f, 16.85f, 6.0f, 17.017f, 6.0f, 17.2f)
                    verticalLineTo(18.0f)
                    close()
                    moveTo(12.0f, 10.0f)
                    curveTo(12.55f, 10.0f, 13.021f, 9.804f, 13.413f, 9.412f)
                    curveTo(13.804f, 9.021f, 14.0f, 8.55f, 14.0f, 8.0f)
                    curveTo(14.0f, 7.45f, 13.804f, 6.979f, 13.413f, 6.588f)
                    curveTo(13.021f, 6.196f, 12.55f, 6.0f, 12.0f, 6.0f)
                    curveTo(11.45f, 6.0f, 10.979f, 6.196f, 10.588f, 6.588f)
                    curveTo(10.196f, 6.979f, 10.0f, 7.45f, 10.0f, 8.0f)
                    curveTo(10.0f, 8.55f, 10.196f, 9.021f, 10.588f, 9.412f)
                    curveTo(10.979f, 9.804f, 11.45f, 10.0f, 12.0f, 10.0f)
                    close()
                }
            }
        }
        .build()
        return personOutlined!!
    }

private var personOutlined: ImageVector? = null

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.padding(12.dp)) {
        Image(imageVector = EstanteIcons.Outlined.Person, contentDescription = "")
    }
}
