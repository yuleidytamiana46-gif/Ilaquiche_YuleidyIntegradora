package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import com.example.tamiana_yuleidy.data.repository.AssetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Entrega los bienes registrados, poniendo primero el último que se guardó. */
class GetRegisteredAssetsUseCase(
    private val assetRepository: AssetRepository,
) {

    operator fun invoke(): Flow<List<DonatedAsset>> =
        assetRepository.getAssetsStream().map { assets ->
            assets.sortedByDescending { it.id }
        }
}
