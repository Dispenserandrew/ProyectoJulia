package com.example.quizpoligonos.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizpoligonos.ui.theme.*

private const val RECIPIENT_EMAIL = "Juliav8@hotmail.com"
private const val EMAIL_SUBJECT   = "Resultado Quiz Polígonos"

/**
 * ResultScreen – Pantalla final con puntaje y acciones.
 *
 * @param score          Respuestas correctas.
 * @param total          Total de preguntas.
 * @param onPlayAgain    Callback para nueva partida.
 * @param onGoHome       Callback para ir al inicio.
 */
@Composable
fun ResultScreen(
    score: Int,
    total: Int,
    onPlayAgain: () -> Unit,
    onGoHome: () -> Unit
) {
    val context    = LocalContext.current
    val percentage = if (total > 0) (score * 100) / total else 0

    val feedbackEmoji = when {
        percentage == 100 -> "🏆"
        percentage >= 80  -> "🌟"
        percentage >= 60  -> "👍"
        percentage >= 40  -> "📚"
        else              -> "💪"
    }
    val feedbackText = when {
        percentage == 100 -> "¡Perfecto! Eres experto en polígonos."
        percentage >= 80  -> "¡Excelente! Muy buen dominio del tema."
        percentage >= 60  -> "¡Buen trabajo! Sigue practicando."
        percentage >= 40  -> "Regular. Repasa ángulos y lados."
        else              -> "Sigue estudiando. ¡Tú puedes mejorar!"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(GradientStart, GradientEnd)))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // ── Trofeo / emoji ────────────────────────────────────────────
            Text(text = feedbackEmoji, fontSize = 72.sp)

            // ── Etiqueta ──────────────────────────────────────────────────
            Text(
                text      = "TU PUNTAJE",
                fontSize  = 14.sp,
                color     = Color.White.copy(alpha = 0.75f),
                letterSpacing = androidx.compose.ui.unit.TextUnit(3f,
                    androidx.compose.ui.unit.TextUnitType.Sp)
            )

            // ── Puntaje numérico ──────────────────────────────────────────
            Text(
                text       = "$score / $total",
                fontSize   = 64.sp,
                fontWeight = FontWeight.Bold,
                color      = Color.White
            )

            // ── Porcentaje ────────────────────────────────────────────────
            Text(
                text     = "($percentage%)",
                fontSize = 22.sp,
                color    = Color.White.copy(alpha = 0.80f)
            )

            // ── Mensaje motivacional ──────────────────────────────────────
            Text(
                text      = feedbackText,
                fontSize  = 16.sp,
                color     = Color.White,
                textAlign = TextAlign.Center
            )

            // ── Tarjeta de acciones ───────────────────────────────────────
            Card(
                shape  = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier            = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // Enviar por correo
                    Button(
                        onClick = {
                            val body = buildEmailBody(score, total, percentage)
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "message/rfc822"
                                putExtra(Intent.EXTRA_EMAIL,   arrayOf(RECIPIENT_EMAIL))
                                putExtra(Intent.EXTRA_SUBJECT, EMAIL_SUBJECT)
                                putExtra(Intent.EXTRA_TEXT,    body)
                            }
                            context.startActivity(
                                Intent.createChooser(intent, "Enviar resultado con…")
                            )
                        },
                        shape    = RoundedCornerShape(12.dp),
                        colors   = ButtonDefaults.buttonColors(containerColor = Indigo600),
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Text("📧  Enviar resultado por correo",
                            fontSize = 15.sp, color = Color.White)
                    }

                    // Jugar de nuevo
                    OutlinedButton(
                        onClick  = onPlayAgain,
                        shape    = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Text("🔄  Jugar de nuevo",
                            fontSize = 15.sp, color = Indigo600)
                    }

                    // Ir al inicio
                    TextButton(
                        onClick  = onGoHome,
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("🏠  Ir al inicio",
                            fontSize = 15.sp, color = TextSecondary)
                    }
                }
            }
        }
    }
}

/** Construye el cuerpo del correo con el resultado detallado. */
private fun buildEmailBody(score: Int, total: Int, percentage: Int): String =
    """
    Hola,

    Aquí está el resultado del Quiz de Polígonos Regulares:

    ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
      Puntaje obtenido : $score de $total
      Porcentaje       : $percentage%
    ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    Este mensaje fue generado automáticamente por la app
    Quiz Polígonos Regulares.
    """.trimIndent()
