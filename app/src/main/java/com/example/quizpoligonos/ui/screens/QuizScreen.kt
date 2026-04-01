package com.example.quizpoligonos.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizpoligonos.data.DataSource
import com.example.quizpoligonos.model.Question
import com.example.quizpoligonos.ui.components.OptionButton
import com.example.quizpoligonos.ui.components.OptionButtonState
import com.example.quizpoligonos.ui.components.ProgressHeader
import com.example.quizpoligonos.ui.theme.*
import kotlinx.coroutines.delay

/**
 * QuizScreen – Pantalla principal del quiz.
 * Equivalente a ui/screens/FeedScreen.kt del proyecto de referencia.
 *
 * Gestiona el estado completo del quiz:
 *  - Lista de preguntas (cargadas de DataSource)
 *  - Pregunta actual y puntaje
 *  - Estado de cada botón (DEFAULT / CORRECT / INCORRECT / REVEALED)
 *  - Navegación entre pantallas
 *
 * @param onQuizFinished  Callback que recibe (score, total) al terminar.
 */
@Composable
fun QuizScreen(
    onQuizFinished: (score: Int, total: Int) -> Unit
) {
    // ── Estado del quiz ───────────────────────────────────────────────────
    val questions     = remember { DataSource.getQuestions() }
    var currentIndex  by remember { mutableIntStateOf(0) }
    var score         by remember { mutableIntStateOf(0) }
    var answered      by remember { mutableStateOf(false) }

    // Estado visual de cada botón (índice 0-3)
    var buttonStates  by remember {
        mutableStateOf(List(4) { OptionButtonState.DEFAULT })
    }

    // Visible: controla la animación de entrada/salida de la tarjeta
    var cardVisible   by remember { mutableStateOf(true) }

    val currentQuestion = questions[currentIndex]

    // ── Función: manejar selección ────────────────────────────────────────
    fun onOptionSelected(selectedIndex: Int) {
        if (answered) return        // Evitar doble respuesta
        answered = true

        val isCorrect = currentQuestion.isCorrect(selectedIndex)
        if (isCorrect) score++

        // Actualizar estados visuales de los botones
        buttonStates = List(4) { i ->
            when {
                i == selectedIndex && isCorrect  -> OptionButtonState.CORRECT
                i == selectedIndex && !isCorrect -> OptionButtonState.INCORRECT
                i == currentQuestion.correctIndex && !isCorrect -> OptionButtonState.REVEALED
                else -> OptionButtonState.DEFAULT
            }
        }
    }

    // ── Efecto: avanzar automáticamente 1.3 s después de responder ────────
    LaunchedEffect(answered) {
        if (!answered) return@LaunchedEffect
        delay(1300L)

        val nextIndex = currentIndex + 1
        if (nextIndex >= questions.size) {
            // Quiz terminado
            onQuizFinished(score, questions.size)
        } else {
            // Animación de transición
            cardVisible  = false
            delay(200L)
            currentIndex = nextIndex
            answered     = false
            buttonStates = List(4) { OptionButtonState.DEFAULT }
            cardVisible  = true
        }
    }

    // ── UI ────────────────────────────────────────────────────────────────
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Barra de progreso
        ProgressHeader(
            current  = currentIndex + 1,
            total    = questions.size,
            score    = score
        )

        // Tarjeta de pregunta con animación de entrada/salida
        AnimatedVisibility(
            visible = cardVisible,
            enter   = fadeIn(tween(250)) + slideInVertically(tween(250)) { it / 8 },
            exit    = fadeOut(tween(150))
        ) {
            QuestionCard(question = currentQuestion)
        }

        // Botones de opciones
        Column(
            modifier            = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            currentQuestion.options.forEachIndexed { index, option ->
                OptionButton(
                    label   = option,
                    state   = buttonStates[index],
                    enabled = !answered,
                    onClick = { onOptionSelected(index) }
                )
            }
        }

        // Explicación (visible tras responder)
        AnimatedVisibility(
            visible = answered && currentQuestion.explanation.isNotBlank(),
            enter   = fadeIn(tween(400)) + expandVertically(tween(400))
        ) {
            ExplanationCard(text = currentQuestion.explanation)
        }
    }
}

// ── Subcomponentes privados ───────────────────────────────────────────────

/**
 * Tarjeta con el enunciado de la pregunta.
 */
@Composable
private fun QuestionCard(question: Question) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors    = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Column {
            // Franja de color superior
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(Indigo600)
            )
            // Texto de la pregunta
            Text(
                text       = question.questionText,
                fontSize   = 19.sp,
                fontWeight = FontWeight.Bold,
                color      = TextPrimary,
                textAlign  = TextAlign.Center,
                lineHeight = 27.sp,
                modifier   = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 28.dp)
            )
        }
    }
}

/**
 * Tarjeta de explicación que aparece tras responder.
 */
@Composable
private fun ExplanationCard(text: String) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = Indigo50)
    ) {
        Row(
            modifier          = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(text = "💡", fontSize = 18.sp)
            Text(
                text     = text,
                fontSize = 14.sp,
                color    = Indigo800,
                lineHeight = 20.sp
            )
        }
    }
}
