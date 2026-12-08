package com.example.tamiana_yuleidy.domain.model

import com.example.tamiana_yuleidy.data.model.DonatedAsset

/** Lo que pasa al intentar guardar un bien: se guardó o el formulario tenía errores. */
sealed interface RegisterAssetResult {

    data class Success(val registeredAsset: DonatedAsset) : RegisterAssetResult

    data class InvalidForm(val validation: AssetFormValidationResult) : RegisterAssetResult
}
