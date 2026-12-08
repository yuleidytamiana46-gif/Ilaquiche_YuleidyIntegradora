package com.example.tamiana_yuleidy.ui.registration

import com.example.tamiana_yuleidy.domain.model.AssetFormInput
import com.example.tamiana_yuleidy.domain.model.AssetFormValidationResult

/**
 * Todo lo que muestra la pantalla de registro: lo escrito, los errores
 * y el nombre del último bien guardado para mostrar el aviso de confirmación.
 */
data class AssetRegistrationUiState(
    val formInput: AssetFormInput = AssetFormInput(),
    val validation: AssetFormValidationResult = AssetFormValidationResult(),
    val isSaving: Boolean = false,
    val lastRegisteredAssetName: String? = null,
)
