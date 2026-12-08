package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.domain.model.AssetFieldError
import com.example.tamiana_yuleidy.domain.model.AssetFormInput
import com.example.tamiana_yuleidy.domain.model.AssetFormValidationResult

/**
 * Revisa que el formulario de registro esté bien llenado.
 * Solo revisa, no guarda nada.
 */
class ValidateAssetFormUseCase {

    operator fun invoke(input: AssetFormInput): AssetFormValidationResult =
        AssetFormValidationResult(
            nameError = validateName(input.name),
            categoryError = if (input.category == null) AssetFieldError.CATEGORY_REQUIRED else null,
            quantityError = validateQuantity(input.quantityText),
            conditionError = if (input.condition == null) AssetFieldError.CONDITION_REQUIRED else null,
            donorNameError = validateDonorName(input.donorName),
        )

    // El nombre es obligatorio y debe tener entre 3 y 50 letras, sin contar espacios al inicio o al final.
    private fun validateName(name: String): AssetFieldError? {
        val trimmedName = name.trim()
        return when {
            trimmedName.isEmpty() -> AssetFieldError.NAME_REQUIRED
            trimmedName.length < NAME_MIN_LENGTH -> AssetFieldError.NAME_TOO_SHORT
            trimmedName.length > NAME_MAX_LENGTH -> AssetFieldError.NAME_TOO_LONG
            else -> null
        }
    }

    // La cantidad es obligatoria y debe ser un número entero entre 1 y 9999.
    private fun validateQuantity(quantityText: String): AssetFieldError? {
        val trimmedQuantity = quantityText.trim()
        if (trimmedQuantity.isEmpty()) return AssetFieldError.QUANTITY_REQUIRED
        // Cosas como 2.5 o diez no son números enteros.
        if (!trimmedQuantity.matches(INTEGER_PATTERN)) return AssetFieldError.QUANTITY_NOT_A_NUMBER
        // Se usa Long para que un número gigante no haga fallar la app.
        val quantity = trimmedQuantity.toLongOrNull()
        return if (quantity == null || quantity !in QUANTITY_MIN..QUANTITY_MAX) {
            AssetFieldError.QUANTITY_OUT_OF_RANGE
        } else {
            null
        }
    }

    // El donante se puede dejar vacío, pero no puede pasar de 60 letras.
    private fun validateDonorName(donorName: String): AssetFieldError? =
        if (donorName.trim().length > DONOR_NAME_MAX_LENGTH) AssetFieldError.DONOR_NAME_TOO_LONG else null

    companion object {
        const val NAME_MIN_LENGTH = 3
        const val NAME_MAX_LENGTH = 50
        const val QUANTITY_MIN = 1L
        const val QUANTITY_MAX = 9_999L
        const val DONOR_NAME_MAX_LENGTH = 60
        private val INTEGER_PATTERN = Regex("^-?\\d+$")
    }
}
