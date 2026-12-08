package com.example.tamiana_yuleidy.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tamiana_yuleidy.FamiliaDeFamiliasApplication
import com.example.tamiana_yuleidy.ui.inventory.AssetListViewModel
import com.example.tamiana_yuleidy.ui.login.LoginViewModel
import com.example.tamiana_yuleidy.ui.registration.AssetRegistrationViewModel

/** Crea los ViewModels y le pasa a cada uno lo que necesita. */
object AppViewModelProvider {

    val Factory = viewModelFactory {
        initializer {
            LoginViewModel(familiaDeFamiliasApplication().container.authenticateVolunteerUseCase)
        }
        initializer {
            AssetRegistrationViewModel(familiaDeFamiliasApplication().container.registerAssetUseCase)
        }
        initializer {
            AssetListViewModel(familiaDeFamiliasApplication().container.getRegisteredAssetsUseCase)
        }
    }
}

private fun CreationExtras.familiaDeFamiliasApplication(): FamiliaDeFamiliasApplication =
    this[AndroidViewModelFactory.APPLICATION_KEY] as FamiliaDeFamiliasApplication
