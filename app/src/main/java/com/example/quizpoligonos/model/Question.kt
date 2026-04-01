package com.example.quizpoligonos.model

/**
 * Modelo de datos para una pregunta del quiz.
 * Equivalente al model/Post.kt del proyecto de referencia.
 *
 * @param id              Identificador único de la pregunta.
 * @param questionText    Enunciado de la pregunta.
 * @param options         Lista de 4 opciones de respuesta.
 * @param correctIndex    Índice (0-3) de la opción correcta.
 * @param explanation     Explicación breve de la respuesta correcta.
 */
data class Question(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String = ""
) {
    /** Verifica si el índice seleccionado es correcto. */
    fun isCorrect(selectedIndex: Int): Boolean = selectedIndex == correctIndex
}
