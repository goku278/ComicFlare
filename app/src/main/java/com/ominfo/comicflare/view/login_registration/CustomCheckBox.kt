import androidx.compose.foundation.Canvas
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.toSize

@Composable
fun CustomCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,

    // size of the checkbox (Dp)
    boxSize: Dp = 24.dp,

    cornerRadius: Dp = 6.dp,

    checkedBorderColor: Color = Color.Red,
    uncheckedBorderColor: Color = Color.Gray,

    borderWidth: Dp = 2.dp,
    checkedFillColor: Color = Color.Black,
    uncheckedFillColor: Color = Color.Transparent,

    checkmarkColor: Color = Color.White,
    checkmarkStrokeWidth: Dp = 2.dp, // use Dp, convert to px inside Canvas
) {
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .size(boxSize)
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current
            ) { onCheckedChange(!checked) }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // `this` is DrawScope; `size` here is the canvas Size (width/height) — no name collision.
            val canvasSize = this.size

            // Convert Dp to px inside DrawScope (Density is available here)
            val strokePx = borderWidth.toPx()
            val cornerPx = cornerRadius.toPx()
            val checkmarkStrokePx = checkmarkStrokeWidth.toPx()

            // Draw border
            drawRoundRect(
                color = if (checked) checkedBorderColor else uncheckedBorderColor,
                style = Stroke(width = strokePx),
                cornerRadius = CornerRadius(cornerPx, cornerPx)
            )

            // Fill background when checked (draw after border so fill covers interior; adjust if you prefer under border)
            if (checked) {
                drawRoundRect(
                    color = checkedFillColor,
                    cornerRadius = CornerRadius(cornerPx, cornerPx)
                )
            } else {
                // optional: draw an explicit transparent background (not required)
                if (uncheckedFillColor != Color.Transparent) {
                    drawRoundRect(
                        color = uncheckedFillColor,
                        cornerRadius = CornerRadius(cornerPx, cornerPx)
                    )
                }
            }

            // Draw checkmark when checked
            if (checked) {
                // Create a simple tick path relative to canvas size
                val path = Path().apply {
                    moveTo(canvasSize.width * 0.25f, canvasSize.height * 0.55f)
                    lineTo(canvasSize.width * 0.45f, canvasSize.height * 0.75f)
                    lineTo(canvasSize.width * 0.75f, canvasSize.height * 0.30f)
                }

                drawPath(
                    path = path,
                    color = checkmarkColor,
                    style = Stroke(width = checkmarkStrokePx, cap = StrokeCap.Round)
                )
            }
        }
    }
}