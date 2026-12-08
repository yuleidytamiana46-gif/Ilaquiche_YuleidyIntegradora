package com.example.tamiana_yuleidy.fake

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import com.example.tamiana_yuleidy.data.repository.AssetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

/** Repositorio de mentira para las pruebas. Guarda los bienes en una lista simple. */
class FakeAssetRepository : AssetRepository {

    private val assets = MutableStateFlow<List<DonatedAsset>>(emptyList())

    override fun getAssetsStream(): Flow<List<DonatedAsset>> = assets

    override suspend fun insertAsset(asset: DonatedAsset): DonatedAsset {
        val stored = asset.copy(id = assets.value.size + 1L)
        assets.value = assets.value + stored
        return stored
    }
}
