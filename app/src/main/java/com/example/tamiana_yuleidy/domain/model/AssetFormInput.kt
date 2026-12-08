package com.example.tamiana_yuleidy.domain.model

import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition

/**
 * Lo que el usuario escribió en el formulario, tal cual, antes de revisarlo.
 * La cantidad es texto porque todavía no sabemos si es un número válido.
 */
data class AssetFormInput(
    val name: String = "",
    val category: AssetCategory? = null,
    val quantityText: String = "",
    val condition: AssetCondition? = null,
    val donorName: String = "",
)
