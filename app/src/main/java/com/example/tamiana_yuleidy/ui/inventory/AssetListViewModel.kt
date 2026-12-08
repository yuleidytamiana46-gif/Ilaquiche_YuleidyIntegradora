package com.example.tamiana_yuleidy.ui.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tamiana_yuleidy.domain.usecase.GetRegisteredAssetsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/** Le entrega a la pantalla la lista de bienes y la actualiza sola cuando cambia. */
class AssetListViewModel(
    getRegisteredAssets: GetRegisteredAssetsUseCase,
) : ViewModel() {

    val uiState: StateFlow<AssetListUiState> = getRegisteredAssets()
        .map { assets -> AssetListUiState(assets = assets) }
        .stateIn(
            scope = viewModelScope,
            // Espera 5 segundos antes de dejar de escuchar, así no se recarga al girar el celular.
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = AssetListUiState(),
        )

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}
