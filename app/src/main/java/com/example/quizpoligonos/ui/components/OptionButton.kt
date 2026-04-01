package com.example.quizpoligonos.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quizpoligonos.ui.theme.*

/**
 * Estados posibles de un botón de opción.
 */
enum class OptionButtonState {
    DEFAULT,    // Sin responder – fondo blanco
    CORRECT,    // Respuesta correcta – verde
    INCORRECT,  // Respuesta incorrecta – rojo
    REVEALED    // Correcta revelada tras fallo – verde claro
}

/**
 * OptionButton – Botón de una opción de respuesta del quiz.
 * Equivalente al componente PostCard.kt del proyecto de referencia.
 *
 * Anima suavemente el cambio de color al revelar la respuesta.
 *
 * @param label       Texto de la opción (ej: "6 lados").
 * @param state       Estado visual del botón.
 * @param enabled     Si el usuario puede pulsar el botón.
 * @param onClick     Callback al pulsar.
 * @param modifier    Modifier externo.
 */
@Composable
fun OptionButton(
    label: String,
    state: OptionButtonState,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Color de fondo animado según el estado
    val backgroundColor by animateColorAsState(
        targetValue = when (state) {
            OptionButtonState.DEFAULT   -> NeutralWhite
            OptionButtonState.CORRECT   -> CorrectGreen
            OptionButtonState.INCORRECT -> IncorrectRed
            OptionButtonState.REVEALED  -> CorrectGreen.copy(alpha = 0.7f)
        },
        animationSpec = tween(durationMillis = 300),
        label = "optionBgColor"
    )

    // Color del texto según el estado
    val textColor = when (state) {
        OptionButtonState.DEFAULT -> TextPrimary
        else                      -> Color.White
    }

    // Borde del botón (solo visible en DEFAULT)
    val borderColor = when (state) {
        OptionButtonState.DEFAULT -> Indigo100
        else                      -> Color.Transparent
    }

    Button(
        onClick  = onClick,
        enabled  = enabled,
        shape    = RoundedCornerShape(14.dp),
        colors   = ButtonDefaults.buttonColors(
            containerColor         = backgroundColor,
            contentColor           = textColor,
            disabledContainerColor = backgroundColor,  // mantener color al deshabilitar
            disabledContentColor   = textColor
        ),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 54.dp)
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        Text(
            text      = label,
            fontSize  = 15.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            color     = textColor
        )
    }
}
