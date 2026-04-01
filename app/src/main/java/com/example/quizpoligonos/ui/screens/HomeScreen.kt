package com.example.quizpoligonos.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizpoligonos.ui.theme.*

/**
 * HomeScreen – Pantalla de bienvenida del Quiz.
 *
 * @param onStartClicked  Callback al pulsar "Iniciar Quiz".
 */
@Composable
fun HomeScreen(onStartClicked: () -> Unit) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(GradientStart, GradientEnd)
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // ── Ícono grande ──────────────────────────────────────────────
            Text(text = "📐", fontSize = 80.sp)

            // ── Título ────────────────────────────────────────────────────
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text       = "Quiz de",
                    fontSize   = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color      = Color.White
                )
                Text(
                    text       = "Polígonos",
                    fontSize   = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color      = Color.White
                )
                Text(
                    text     = "Regulares",
                    fontSize = 22.sp,
                    color    = Color.White.copy(alpha = 0.75f)
                )
            }

            // ── Tarjeta de información ────────────────────────────────────
            Card(
                shape  = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.18f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier            = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    InfoRow(icon = "📋", text = "10 preguntas de opción múltiple")
                    InfoRow(icon = "✅", text = "Retroalimentación inmediata")
                    InfoRow(icon = "🔀", text = "Orden aleatorio cada partida")
                    InfoRow(icon = "📧", text = "Resultado enviado por correo")
                }
            }

            // ── Botón Iniciar ─────────────────────────────────────────────
            Button(
                onClick  = onStartClicked,
                shape    = RoundedCornerShape(28.dp),
                colors   = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor   = Indigo700
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(
                    text       = "🚀  Iniciar Quiz",
                    fontSize   = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun InfoRow(icon: String, text: String) {
    Row(
        verticalAlignment      = Alignment.CenterVertically,
        horizontalArrangement  = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = icon, fontSize = 16.sp)
        Text(text = text, fontSize = 14.sp, color = Color.White)
    }
}
