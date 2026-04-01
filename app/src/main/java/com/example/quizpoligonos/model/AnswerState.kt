package com.example.quizpoligonos.model

/**
 * Representa el estado de una respuesta individual durante el quiz.
 * Equivalente a model/Story.kt del proyecto de referencia.
 *
 * @param questionId      ID de la pregunta respondida.
 * @param selectedIndex   Índice que eligió el usuario (-1 = sin responder).
 * @param isAnswered      true si el usuario ya respondió esta pregunta.
 */
data class AnswerState(
    val questionId: Int,
    val selectedIndex: Int = -1,
    val isAnswered: Boolean = false
)
