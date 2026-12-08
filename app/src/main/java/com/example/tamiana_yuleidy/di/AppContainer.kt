package com.example.tamiana_yuleidy.di

import com.example.tamiana_yuleidy.domain.usecase.AuthenticateVolunteerUseCase
import com.example.tamiana_yuleidy.domain.usecase.GetRegisteredAssetsUseCase
import com.example.tamiana_yuleidy.domain.usecase.RegisterAssetUseCase

/** Lista lo que necesitan las pantallas para funcionar. */
interface AppContainer {
    val authenticateVolunteerUseCase: AuthenticateVolunteerUseCase
    val registerAssetUseCase: RegisterAssetUseCase
    val getRegisteredAssetsUseCase: GetRegisteredAssetsUseCase
}
