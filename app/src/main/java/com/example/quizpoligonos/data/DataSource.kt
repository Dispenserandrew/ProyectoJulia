package com.example.quizpoligonos.data

import com.example.quizpoligonos.model.Question

/**
 * DataSource – Fuente única de datos del quiz.
 * Equivalente a data/DataSource.kt del proyecto de referencia.
 *
 * Contiene el banco completo de preguntas sobre polígonos regulares.
 * Cada partida usa [getQuestions] que devuelve 10 preguntas en orden aleatorio.
 */
object DataSource {

    /** Banco completo de preguntas (25 preguntas). */
    private val allQuestions = listOf(

        // ── Nombres y número de lados ─────────────────────────────────────
        Question(
            id = 1,
            questionText = "¿Cuántos lados tiene un hexágono regular?",
            options = listOf("5", "6", "7", "8"),
            correctIndex = 1,
            explanation = "Hexa = 6 en griego."
        ),
        Question(
            id = 2,
            questionText = "¿Cuántos lados tiene un pentágono regular?",
            options = listOf("4", "5", "6", "7"),
            correctIndex = 1,
            explanation = "Penta = 5 en griego."
        ),
        Question(
            id = 3,
            questionText = "¿Cómo se llama el polígono regular de 8 lados?",
            options = listOf("Heptágono", "Octágono", "Nonágono", "Decágono"),
            correctIndex = 1,
            explanation = "Octo = 8 en latín."
        ),
        Question(
            id = 4,
            questionText = "¿Cuántos lados tiene un decágono regular?",
            options = listOf("8", "9", "10", "12"),
            correctIndex = 2,
            explanation = "Deca = 10 en griego."
        ),
        Question(
            id = 5,
            questionText = "¿Cómo se llama el polígono regular de 3 lados?",
            options = listOf("Cuadrado", "Triángulo equilátero", "Pentágono", "Rombo"),
            correctIndex = 1,
            explanation = "Tri = 3 lados iguales."
        ),
        Question(
            id = 6,
            questionText = "¿Cuántos lados tiene un heptágono regular?",
            options = listOf("6", "7", "8", "9"),
            correctIndex = 1,
            explanation = "Hepta = 7 en griego."
        ),
        Question(
            id = 7,
            questionText = "¿Cómo se llama el polígono regular de 12 lados?",
            options = listOf("Decágono", "Endecágono", "Dodecágono", "Icosígono"),
            correctIndex = 2,
            explanation = "Dodeca = 12 en griego."
        ),
        Question(
            id = 8,
            questionText = "¿Cuántos lados tiene un nonágono?",
            options = listOf("7", "8", "9", "10"),
            correctIndex = 2,
            explanation = "Nona = 9 en latín."
        ),

        // ── Ángulos interiores ────────────────────────────────────────────
        Question(
            id = 9,
            questionText = "¿Cuánto mide cada ángulo interior de un triángulo equilátero?",
            options = listOf("45°", "60°", "90°", "120°"),
            correctIndex = 1,
            explanation = "180° ÷ 3 = 60°"
        ),
        Question(
            id = 10,
            questionText = "¿Cuánto mide cada ángulo interior de un cuadrado?",
            options = listOf("45°", "60°", "90°", "120°"),
            correctIndex = 2,
            explanation = "360° ÷ 4 = 90°"
        ),
        Question(
            id = 11,
            questionText = "¿Cuánto mide cada ángulo interior de un hexágono regular?",
            options = listOf("108°", "120°", "135°", "144°"),
            correctIndex = 1,
            explanation = "(6-2)×180°÷6 = 120°"
        ),
        Question(
            id = 12,
            questionText = "¿Cuánto mide cada ángulo interior de un pentágono regular?",
            options = listOf("100°", "108°", "110°", "120°"),
            correctIndex = 1,
            explanation = "(5-2)×180°÷5 = 108°"
        ),
        Question(
            id = 13,
            questionText = "¿Cuánto mide cada ángulo interior de un octágono regular?",
            options = listOf("120°", "130°", "135°", "140°"),
            correctIndex = 2,
            explanation = "(8-2)×180°÷8 = 135°"
        ),
        Question(
            id = 14,
            questionText = "¿Cuánto mide cada ángulo interior de un decágono regular?",
            options = listOf("140°", "144°", "150°", "160°"),
            correctIndex = 1,
            explanation = "(10-2)×180°÷10 = 144°"
        ),

        // ── Fórmulas ──────────────────────────────────────────────────────
        Question(
            id = 15,
            questionText = "La fórmula del ángulo interior de un polígono regular de n lados es:",
            options = listOf("(n-1)×180°/n", "(n-2)×180°/n", "360°/n", "180°/n"),
            correctIndex = 1,
            explanation = "Se basa en la suma de ángulos = (n-2)×180°"
        ),
        Question(
            id = 16,
            questionText = "¿Cuánto suman los ángulos interiores de un pentágono?",
            options = listOf("360°", "450°", "540°", "720°"),
            correctIndex = 2,
            explanation = "(5-2)×180° = 540°"
        ),
        Question(
            id = 17,
            questionText = "¿Cuánto suman los ángulos interiores de un hexágono?",
            options = listOf("540°", "620°", "720°", "900°"),
            correctIndex = 2,
            explanation = "(6-2)×180° = 720°"
        ),
        Question(
            id = 18,
            questionText = "¿Cuánto suman los ángulos interiores de un cuadrilátero?",
            options = listOf("180°", "270°", "360°", "540°"),
            correctIndex = 2,
            explanation = "(4-2)×180° = 360°"
        ),

        // ── Ángulos exteriores ────────────────────────────────────────────
        Question(
            id = 19,
            questionText = "La suma de los ángulos exteriores de cualquier polígono convexo es:",
            options = listOf("180°", "270°", "360°", "Depende de los lados"),
            correctIndex = 2,
            explanation = "Siempre es 360°, sin importar el número de lados."
        ),
        Question(
            id = 20,
            questionText = "¿Cuánto mide cada ángulo exterior de un hexágono regular?",
            options = listOf("45°", "60°", "72°", "90°"),
            correctIndex = 1,
            explanation = "360°÷6 = 60°"
        ),
        Question(
            id = 21,
            questionText = "¿Cuánto mide cada ángulo exterior de un cuadrado?",
            options = listOf("45°", "60°", "90°", "120°"),
            correctIndex = 2,
            explanation = "360°÷4 = 90°"
        ),

        // ── Propiedades ───────────────────────────────────────────────────
        Question(
            id = 22,
            questionText = "¿Qué define a un polígono REGULAR?",
            options = listOf(
                "Todos sus ángulos son iguales",
                "Todos sus lados son iguales",
                "Todos sus lados Y ángulos son iguales",
                "Tiene más de 4 lados"
            ),
            correctIndex = 2,
            explanation = "Regular = equilátero (lados) + equiángulo (ángulos)."
        ),
        Question(
            id = 23,
            questionText = "¿Cuántos ejes de simetría tiene un pentágono regular?",
            options = listOf("3", "4", "5", "6"),
            correctIndex = 2,
            explanation = "Cada vértice genera un eje → 5 ejes."
        ),
        Question(
            id = 24,
            questionText = "¿Cuántas diagonales tiene un hexágono?",
            options = listOf("6", "7", "9", "12"),
            correctIndex = 2,
            explanation = "n(n-3)/2 = 6×3/2 = 9 diagonales."
        ),
        Question(
            id = 25,
            questionText = "Un polígono regular de 4 lados también se conoce como:",
            options = listOf("Rombo", "Cuadrado", "Rectángulo", "Trapecio"),
            correctIndex = 1,
            explanation = "Cuadrado: 4 lados iguales Y 4 ángulos de 90°."
        )
    )

    /**
     * Retorna 10 preguntas aleatorias del banco.
     * El orden cambia en cada partida gracias a [shuffled].
     */
    fun getQuestions(): List<Question> = allQuestions.shuffled().take(10)
}
