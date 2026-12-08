package com.example.tamiana_yuleidy.di

import com.example.tamiana_yuleidy.data.repository.AssetRepository
import com.example.tamiana_yuleidy.data.repository.AuthRepository
import com.example.tamiana_yuleidy.data.repository.DefaultAssetRepository
import com.example.tamiana_yuleidy.data.repository.DefaultAuthRepository
import com.example.tamiana_yuleidy.data.source.AssetInMemoryDataSource
import com.example.tamiana_yuleidy.data.source.VolunteerInMemoryDataSource
import com.example.tamiana_yuleidy.domain.usecase.AuthenticateVolunteerUseCase
import com.example.tamiana_yuleidy.domain.usecase.GetRegisteredAssetsUseCase
import com.example.tamiana_yuleidy.domain.usecase.RegisterAssetUseCase
import com.example.tamiana_yuleidy.domain.usecase.ValidateAssetFormUseCase

/**
 * Crea las piezas de la app y las conecta entre sí.
 * Se crea una sola vez, así todas las pantallas ven el mismo inventario.
 */
class DefaultAppContainer : AppContainer {

    private val assetRepository: AssetRepository by lazy {
        DefaultAssetRepository(AssetInMemoryDataSource())
    }

    private val authRepository: AuthRepository by lazy {
        DefaultAuthRepository(VolunteerInMemoryDataSource())
    }

    override val authenticateVolunteerUseCase: AuthenticateVolunteerUseCase by lazy {
        AuthenticateVolunteerUseCase(authRepository)
    }

    override val registerAssetUseCase: RegisterAssetUseCase by lazy {
        RegisterAssetUseCase(assetRepository, ValidateAssetFormUseCase())
    }

    override val getRegisteredAssetsUseCase: GetRegisteredAssetsUseCase by lazy {
        GetRegisteredAssetsUseCase(assetRepository)
    }
}
