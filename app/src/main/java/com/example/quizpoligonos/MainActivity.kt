package com.example.quizpoligonos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.quizpoligonos.ui.screens.HomeScreen
import com.example.quizpoligonos.ui.screens.QuizScreen
import com.example.quizpoligonos.ui.screens.ResultScreen
import com.example.quizpoligonos.ui.theme.QuizPoligonosTheme

/**
 * MainActivity – Punto de entrada de la aplicación.
 *
 * Usa un estado [AppScreen] para navegar entre las tres pantallas
 * sin necesidad de múltiples Activities ni Navigation Component.
 *
 * Flujo:
 *   HOME  →  QUIZ  →  RESULT  →  HOME / QUIZ
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()           // Pantalla completa (edge-to-edge)
        setContent {
            QuizPoligonosTheme {
                QuizApp()
            }
        }
    }
}

/** Pantallas posibles de la app. */
private sealed class AppScreen {
    data object Home   : AppScreen()
    data object Quiz   : AppScreen()
    data class  Result(val score: Int, val total: Int) : AppScreen()
}

/**
 * QuizApp – Composable raíz que gestiona la navegación entre pantallas.
 */
@Composable
private fun QuizApp() {
    // Pantalla actual (empieza en Home)
    var screen by remember { mutableStateOf<AppScreen>(AppScreen.Home) }

    when (val s = screen) {

        // ── Pantalla de inicio ────────────────────────────────────────────
        AppScreen.Home -> HomeScreen(
            onStartClicked = { screen = AppScreen.Quiz }
        )

        // ── Pantalla del quiz ─────────────────────────────────────────────
        AppScreen.Quiz -> QuizScreen(
            onQuizFinished = { score, total ->
                screen = AppScreen.Result(score, total)
            }
        )

        // ── Pantalla de resultados ────────────────────────────────────────
        is AppScreen.Result -> ResultScreen(
            score       = s.score,
            total       = s.total,
            onPlayAgain = { screen = AppScreen.Quiz },
            onGoHome    = { screen = AppScreen.Home }
        )
    }
}
