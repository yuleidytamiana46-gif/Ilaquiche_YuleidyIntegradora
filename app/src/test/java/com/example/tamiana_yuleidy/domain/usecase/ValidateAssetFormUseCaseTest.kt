package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition
import com.example.tamiana_yuleidy.domain.model.AssetFieldError
import com.example.tamiana_yuleidy.domain.model.AssetFormInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Prueba la validación del formulario con datos normales, en el límite y con errores. */
class ValidateAssetFormUseCaseTest {

    private val validateAssetForm = ValidateAssetFormUseCase()

    // Formulario bien llenado. Cada prueba cambia solo un campo para ver qué pasa.
    private val validInput = AssetFormInput(
        name = "Arroz 2 kg",
        category = AssetCategory.FOOD,
        quantityText = "20",
        condition = AssetCondition.NEW,
        donorName = "Supermercado La Favorita",
    )

    @Test
    fun validInput_isValid() {
        assertTrue(validateAssetForm(validInput).isValid)
    }

    @Test
    fun emptyForm_reportsAllRequiredFields() {
        val result = validateAssetForm(AssetFormInput())
        assertEquals(AssetFieldError.NAME_REQUIRED, result.nameError)
        assertEquals(AssetFieldError.CATEGORY_REQUIRED, result.categoryError)
        assertEquals(AssetFieldError.QUANTITY_REQUIRED, result.quantityError)
        assertEquals(AssetFieldError.CONDITION_REQUIRED, result.conditionError)
        // El donante no es obligatorio, así que no debe dar error.
        assertNull(result.donorNameError)
        assertFalse(result.isValid)
    }

    @Test
    fun nameWithOnlySpaces_isRequiredError() {
        assertEquals(AssetFieldError.NAME_REQUIRED, validateAssetForm(validInput.copy(name = "   ")).nameError)
    }

    @Test
    fun nameAtLengthLimits_isValid() {
        assertNull(validateAssetForm(validInput.copy(name = "Pan")).nameError)
        assertNull(validateAssetForm(validInput.copy(name = "a".repeat(50))).nameError)
    }

    @Test
    fun nameOutsideLengthLimits_isInvalid() {
        assertEquals(AssetFieldError.NAME_TOO_SHORT, validateAssetForm(validInput.copy(name = "Té")).nameError)
        assertEquals(
            AssetFieldError.NAME_TOO_LONG,
            validateAssetForm(validInput.copy(name = "a".repeat(51))).nameError,
        )
    }

    @Test
    fun quantityAtLimits_isValid() {
        assertNull(validateAssetForm(validInput.copy(quantityText = "1")).quantityError)
        assertNull(validateAssetForm(validInput.copy(quantityText = "9999")).quantityError)
    }

    @Test
    fun quantityOutOfRange_isInvalid() {
        listOf("0", "-5", "10000", "99999999999999999999").forEach { quantity ->
            assertEquals(
                "cantidad $quantity",
                AssetFieldError.QUANTITY_OUT_OF_RANGE,
                validateAssetForm(validInput.copy(quantityText = quantity)).quantityError,
            )
        }
    }

    @Test
    fun quantityNotInteger_isInvalid() {
        listOf("2.5", "diez", "1e3", "5 kg").forEach { quantity ->
            assertEquals(
                "cantidad $quantity",
                AssetFieldError.QUANTITY_NOT_A_NUMBER,
                validateAssetForm(validInput.copy(quantityText = quantity)).quantityError,
            )
        }
    }

    @Test
    fun donorNameTooLong_isInvalid() {
        assertNull(validateAssetForm(validInput.copy(donorName = "")).donorNameError)
        assertNull(validateAssetForm(validInput.copy(donorName = "d".repeat(60))).donorNameError)
        assertEquals(
            AssetFieldError.DONOR_NAME_TOO_LONG,
            validateAssetForm(validInput.copy(donorName = "d".repeat(61))).donorNameError,
        )
    }
}
