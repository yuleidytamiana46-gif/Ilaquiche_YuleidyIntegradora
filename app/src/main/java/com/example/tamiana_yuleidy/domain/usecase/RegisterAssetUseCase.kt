package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import com.example.tamiana_yuleidy.data.repository.AssetRepository
import com.example.tamiana_yuleidy.domain.model.AssetFormInput
import com.example.tamiana_yuleidy.domain.model.RegisterAssetResult

/**
 * Guarda un bien nuevo, pero solo si el formulario está bien.
 * La hora actual se recibe desde afuera para poder fijarla en las pruebas.
 */
class RegisterAssetUseCase(
    private val assetRepository: AssetRepository,
    private val validateAssetForm: ValidateAssetFormUseCase,
    private val currentTimeMillis: () -> Long = System::currentTimeMillis,
) {

    suspend operator fun invoke(input: AssetFormInput): RegisterAssetResult {
        // Se revisa otra vez aquí para que nunca se guarde un bien con datos incorrectos.
        val validation = validateAssetForm(input)
        if (!validation.isValid) return RegisterAssetResult.InvalidForm(validation)

        // Si pasó la revisión, ya sabemos que la categoría y el estado no están vacíos
        // y que la cantidad es un número.
        val assetToRegister = DonatedAsset(
            name = input.name.trim(),
            category = requireNotNull(input.category),
            quantity = input.quantityText.trim().toInt(),
            condition = requireNotNull(input.condition),
            donorName = input.donorName.trim(),
            registeredAtMillis = currentTimeMillis(),
        )
        return RegisterAssetResult.Success(assetRepository.insertAsset(assetToRegister))
    }
}
