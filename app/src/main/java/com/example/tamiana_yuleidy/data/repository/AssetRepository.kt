package com.example.tamiana_yuleidy.data.repository

import com.example.tamiana_yuleidy.data.model.DonatedAsset
import kotlinx.coroutines.flow.Flow

/**
 * Define qué se puede hacer con los bienes donados: verlos y agregar uno nuevo.
 * El resto de la app usa esta interfaz y no la clase que guarda los datos,
 * así se puede cambiar dónde se guardan sin tocar nada más.
 */
interface AssetRepository {

    /** Entrega la lista de bienes y la vuelve a enviar cada vez que cambia. */
    fun getAssetsStream(): Flow<List<DonatedAsset>>

    /** Guarda un bien y lo devuelve ya con su id. */
    suspend fun insertAsset(asset: DonatedAsset): DonatedAsset
}
