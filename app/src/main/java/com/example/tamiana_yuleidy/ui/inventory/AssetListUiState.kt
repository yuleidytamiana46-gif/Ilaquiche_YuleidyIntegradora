package com.example.tamiana_yuleidy.ui.inventory

import com.example.tamiana_yuleidy.data.model.DonatedAsset

/** Lo que muestra la pantalla del inventario. */
data class AssetListUiState(
    val assets: List<DonatedAsset> = emptyList(),
) {
    /** Cuántas unidades hay en total sumando todos los bienes. */
    val totalUnits: Int
        get() = assets.sumOf { it.quantity }
}
