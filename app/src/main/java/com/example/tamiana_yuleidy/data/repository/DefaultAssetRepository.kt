package com.example.tamiana_yuleidy.data.repository

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import com.example.tamiana_yuleidy.data.source.AssetInMemoryDataSource
import kotlinx.coroutines.flow.Flow

/** Versión del repositorio que usa la app. Por ahora guarda todo en memoria. */
class DefaultAssetRepository(
    private val assetDataSource: AssetInMemoryDataSource,
) : AssetRepository {

    override fun getAssetsStream(): Flow<List<DonatedAsset>> = assetDataSource.assets

    override suspend fun insertAsset(asset: DonatedAsset): DonatedAsset =
        assetDataSource.insert(asset)
}
