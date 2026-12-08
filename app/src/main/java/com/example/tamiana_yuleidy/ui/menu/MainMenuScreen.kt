package com.example.tamiana_yuleidy.ui.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.tamiana_yuleidy.R
import com.example.tamiana_yuleidy.ui.common.InventoryTopAppBar

/**
 * Menú principal. No necesita ViewModel porque no guarda nada:
 * solo saluda al voluntario y lleva a las otras pantallas.
 */
@Composable
fun MainMenuScreen(
    volunteerName: String,
    onRegisterAssetClick: () -> Unit,
    onViewInventoryClick: () -> Unit,
    onLogOutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = { InventoryTopAppBar(title = stringResource(R.string.menu_title), canNavigateBack = false) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(text = stringResource(R.string.menu_welcome, volunteerName))

            Button(onClick = onRegisterAssetClick, shape = RectangleShape, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.menu_register_asset))
            }
            Button(onClick = onViewInventoryClick, shape = RectangleShape, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.menu_view_inventory))
            }
            OutlinedButton(onClick = onLogOutClick, shape = RectangleShape, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.menu_log_out))
            }
        }
    }
}
