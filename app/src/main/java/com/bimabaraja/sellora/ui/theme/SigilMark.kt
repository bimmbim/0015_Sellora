package com.bimabaraja.sellora.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Lambang dekoratif bergaya engraving: belah ketupat ganda dengan garis silang.
 * Dipakai sebagai aksen visual khas Sellora, bukan ikon fungsional.
 */
@Composable
fun SigilMark(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    tint: Color = MaterialTheme.colorScheme.primary
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = Stroke(width = w / 22f)

        // Belah ketupat luar
        val outer = listOf(
            Offset(w / 2f, 0f),
            Offset(w, h / 2f),
            Offset(w / 2f, h),
            Offset(0f, h / 2f)
        )
        outer.forEachIndexed { index, start ->
            drawLine(tint, start, outer[(index + 1) % outer.size], strokeWidth = stroke.width)
        }

        // Belah ketupat dalam
        val inset = w / 5f
        val inner = listOf(
            Offset(w / 2f, inset),
            Offset(w - inset, h / 2f),
            Offset(w / 2f, h - inset),
            Offset(inset, h / 2f)
        )
        inner.forEachIndexed { index, start ->
            drawLine(
                tint.copy(alpha = 0.55f),
                start,
                inner[(index + 1) % inner.size],
                strokeWidth = stroke.width * 0.7f
            )
        }

        // Garis silang tipis
        drawLine(tint.copy(alpha = 0.35f), Offset(0f, h / 2f), Offset(w, h / 2f), strokeWidth = 1f)
        drawLine(tint.copy(alpha = 0.35f), Offset(w / 2f, 0f), Offset(w / 2f, h), strokeWidth = 1f)

        // Titik pusat
        drawCircle(tint, radius = w / 14f, center = Offset(w / 2f, h / 2f))
    }
}
