package com.example.tamiana_yuleidy.data.source

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

/**
 * Guarda los bienes en memoria mientras la app está abierta.
 * Al cerrarla se pierde todo. Más adelante se puede cambiar por una base de datos
 * sin tocar las pantallas.
 */
class AssetInMemoryDataSource {

    private val nextAssetId = AtomicLong(1)

    // Solo esta clase puede modificar la lista. Afuera se entrega una versión de solo lectura.
    private val storedAssets = MutableStateFlow<List<DonatedAsset>>(emptyList())

    val assets: StateFlow<List<DonatedAsset>> = storedAssets.asStateFlow()

    /** Le pone un id nuevo al bien, lo agrega a la lista y lo devuelve ya con su id. */
    fun insert(asset: DonatedAsset): DonatedAsset {
        val assetWithId = asset.copy(id = nextAssetId.getAndIncrement())
        storedAssets.update { currentAssets -> currentAssets + assetWithId }
        return assetWithId
    }
}
