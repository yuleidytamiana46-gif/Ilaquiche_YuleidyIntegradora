package com.example.tamiana_yuleidy.ui.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import com.example.tamiana_yuleidy.R

/**
 * Campo de texto del formulario. Debajo muestra el error si lo hay
 * y si no, cuántas letras lleva escritas.
 */
@Composable
fun ValidatedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    errorMessage: String?,
    modifier: Modifier = Modifier,
    maxLength: Int? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = errorMessage != null,
        singleLine = true,
        keyboardOptions = keyboardOptions,
        supportingText = {
            when {
                errorMessage != null -> Text(errorMessage)
                maxLength != null -> Text(
                    stringResource(R.string.registration_character_counter, value.trim().length, maxLength),
                )
            }
        },
        // Así TalkBack lee el error cuando la persona llega a este campo.
        modifier = modifier
            .fillMaxWidth()
            .semantics { if (errorMessage != null) error(errorMessage) },
    )
}
