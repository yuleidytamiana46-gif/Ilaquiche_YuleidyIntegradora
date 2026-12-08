package com.example.tamiana_yuleidy.data.model

/**
 * Un bien que alguien donó a la Fundación y que queda registrado en el inventario.
 * Si el donante no dejó su nombre, donorName queda vacío.
 * La fecha de registro se guarda en milisegundos.
 */
data class DonatedAsset(
    val id: Long = 0,
    val name: String,
    val category: AssetCategory,
    val quantity: Int,
    val condition: AssetCondition,
    val donorName: String,
    val registeredAtMillis: Long,
)
