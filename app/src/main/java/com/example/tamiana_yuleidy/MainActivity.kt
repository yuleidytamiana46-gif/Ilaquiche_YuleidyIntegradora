package com.example.tamiana_yuleidy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tamiana_yuleidy.ui.navigation.InventoryNavHost
import com.example.tamiana_yuleidy.ui.theme.FamiliaDeFamiliasTheme

/** La única Activity de la app. El cambio entre pantallas lo hace Navigation Compose. */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FamiliaDeFamiliasTheme {
                InventoryNavHost()
            }
        }
    }
}
