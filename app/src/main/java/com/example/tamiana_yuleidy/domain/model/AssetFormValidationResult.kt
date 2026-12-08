package com.example.tamiana_yuleidy.domain.model

/** Guarda el error de cada campo. Si un campo está en null es porque está bien. */
data class AssetFormValidationResult(
    val nameError: AssetFieldError? = null,
    val categoryError: AssetFieldError? = null,
    val quantityError: AssetFieldError? = null,
    val conditionError: AssetFieldError? = null,
    val donorNameError: AssetFieldError? = null,
) {
    /** El formulario está bien solo si ningún campo tiene error. */
    val isValid: Boolean
        get() = listOf(nameError, categoryError, quantityError, conditionError, donorNameError)
            .all { it == null }
}
