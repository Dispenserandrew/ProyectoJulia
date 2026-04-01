package com.example.quizpoligonos.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizpoligonos.ui.theme.*

/**
 * ProgressHeader – Barra de progreso y contador de preguntas.
 * Equivalente a ui/components/StoryRows.kt del proyecto de referencia.
 *
 * @param current   Número de pregunta actual (1-based).
 * @param total     Total de preguntas.
 * @param score     Puntaje acumulado actual.
 */
@Composable
fun ProgressHeader(
    current: Int,
    total: Int,
    score: Int,
    modifier: Modifier = Modifier
) {
    // Progreso animado (0f a 1f)
    val progress by animateFloatAsState(
        targetValue    = current.toFloat() / total.toFloat(),
        animationSpec  = tween(durationMillis = 500),
        label          = "quizProgress"
    )

    Column(modifier = modifier.fillMaxWidth()) {

        // ── Fila: "Pregunta X de Y" | "Puntaje: Z" ───────────────────────
        Row(
            modifier            = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment   = Alignment.CenterVertically
        ) {
            Text(
                text     = "Pregunta $current de $total",
                fontSize = 13.sp,
                color    = TextSecondary
            )
            Text(
                text     = "✅  $score pts",
                fontSize = 13.sp,
                color    = Indigo600
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Barra de progreso ─────────────────────────────────────────────
        LinearProgressIndicator(
            progress          = { progress },
            modifier          = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp)),
            color             = Indigo600,
            trackColor        = Indigo100,
            strokeCap         = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}
