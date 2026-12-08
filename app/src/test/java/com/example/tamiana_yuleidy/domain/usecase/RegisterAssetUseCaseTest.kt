package com.example.tamiana_yuleidy.domain.usecase

import com.example.tamiana_yuleidy.data.model.AssetCategory
import com.example.tamiana_yuleidy.data.model.AssetCondition
import com.example.tamiana_yuleidy.domain.model.AssetFormInput
import com.example.tamiana_yuleidy.domain.model.RegisterAssetResult
import com.example.tamiana_yuleidy.fake.FakeAssetRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Prueba que los bienes se guarden bien y que la lista salga ordenada. */
class RegisterAssetUseCaseTest {

    private val fixedTimeMillis = 1_795_000_000_000L
    private val assetRepository = FakeAssetRepository()
    private val registerAsset = RegisterAssetUseCase(
        assetRepository = assetRepository,
        validateAssetForm = ValidateAssetFormUseCase(),
        currentTimeMillis = { fixedTimeMillis },
    )
    private val getRegisteredAssets = GetRegisteredAssetsUseCase(assetRepository)

    @Test
    fun validInput_savesTrimmedAsset() = runBlocking {
        val result = registerAsset(
            AssetFormInput(
                name = "  Leche en polvo  ",
                category = AssetCategory.FOOD,
                quantityText = " 12 ",
                condition = AssetCondition.NEW,
                donorName = "",
            ),
        )

        assertTrue(result is RegisterAssetResult.Success)
        val saved = (result as RegisterAssetResult.Success).registeredAsset
        assertEquals("Leche en polvo", saved.name)
        assertEquals(12, saved.quantity)
        assertEquals(fixedTimeMillis, saved.registeredAtMillis)
        assertEquals(1, getRegisteredAssets().first().size)
    }

    @Test
    fun invalidInput_doesNotSave() = runBlocking {
        val result = registerAsset(AssetFormInput(name = "Pañales", quantityText = "0"))

        assertTrue(result is RegisterAssetResult.InvalidForm)
        assertTrue(getRegisteredAssets().first().isEmpty())
    }

    @Test
    fun fiveFoundationAssets_areListedNewestFirst() = runBlocking {
        val foundationAssets = listOf(
            "Arroz 2 kg" to AssetCategory.FOOD,
            "Chompas de niño" to AssetCategory.CLOTHING,
            "Paracetamol 500 mg" to AssetCategory.MEDICINE,
            "Cuadernos universitarios" to AssetCategory.SCHOOL_SUPPLIES,
            "Colchón de 1 plaza" to AssetCategory.FURNITURE,
        )
        foundationAssets.forEach { (name, category) ->
            registerAsset(AssetFormInput(name, category, "5", AssetCondition.USED_GOOD, ""))
        }

        val listed = getRegisteredAssets().first()
        assertEquals(5, listed.size)
        assertEquals("Colchón de 1 plaza", listed.first().name)
        assertEquals("Arroz 2 kg", listed.last().name)
    }
}
