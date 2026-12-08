package com.example.tamiana_yuleidy.ui.inventory

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tamiana_yuleidy.R
import com.example.tamiana_yuleidy.data.model.DonatedAsset
import com.example.tamiana_yuleidy.ui.AppViewModelProvider
import com.example.tamiana_yuleidy.ui.common.InventoryTopAppBar
import com.example.tamiana_yuleidy.ui.common.labelRes
import java.text.DateFormat
import java.util.Date

/** Conecta la pantalla del inventario con su ViewModel. */
@Composable
fun AssetListScreen(
    onNavigateUp: () -> Unit,
    viewModel: AssetListViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    // Solo escucha los cambios mientras la pantalla está visible.
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            InventoryTopAppBar(
                title = stringResource(R.string.inventory_title),
                canNavigateBack = true,
                onNavigateUp = onNavigateUp,
            )
        },
    ) { innerPadding ->
        AssetListContent(uiState = uiState, modifier = Modifier.padding(innerPadding))
    }
}

/** Muestra el resumen y la lista de bienes. */
@Composable
fun AssetListContent(
    uiState: AssetListUiState,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.inventory_summary, uiState.assets.size, uiState.totalUnits),
            modifier = Modifier.padding(16.dp),
        )
        if (uiState.assets.isEmpty()) {
            Text(
                text = stringResource(R.string.inventory_empty),
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        } else {
            // LazyColumn solo dibuja las filas que se ven en pantalla.
            LazyColumn {
                // Usar el id como key ayuda a Compose a no confundir las filas cuando la lista cambia.
                items(items = uiState.assets, key = { asset -> asset.id }) { asset ->
                    DonatedAssetListItem(asset = asset)
                    HorizontalDivider()
                }
            }
        }
    }
}

/** Una fila del inventario con los datos de un bien. */
@Composable
private fun DonatedAssetListItem(
    asset: DonatedAsset,
    modifier: Modifier = Modifier,
) {
    val dateFormatter = remember { DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT) }

    ListItem(
        headlineContent = { Text(asset.name) },
        supportingContent = {
            Column {
                // Escribe 1 unidad o varias unidades según la cantidad.
                Text(
                    pluralStringResource(
                        R.plurals.inventory_item_detail,
                        asset.quantity,
                        stringResource(asset.category.labelRes()),
                        asset.quantity,
                        stringResource(asset.condition.labelRes()),
                    ),
                )
                Text(
                    if (asset.donorName.isBlank()) {
                        stringResource(R.string.inventory_item_anonymous_donor)
                    } else {
                        stringResource(R.string.inventory_item_donor, asset.donorName)
                    },
                )
                Text(
                    stringResource(
                        R.string.inventory_item_registered_at,
                        dateFormatter.format(Date(asset.registeredAtMillis)),
                    ),
                )
            }
        },
        // TalkBack lee toda la fila de una vez en lugar de línea por línea.
        modifier = modifier.semantics(mergeDescendants = true) {},
    )
}
