package com.david.deeplinks.features.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.core.net.toUri

@Composable
fun HomeScreen(
    onNavigateToWeb: (String) -> Unit,
    onNavigateToApp: (String) -> Unit
) {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Simulación API -> Web Link
        Button(onClick = {
            val urlFromApi = "https://www.eneba.com/store/games"
            onNavigateToWeb(urlFromApi)
        }) {
            Text("Probar Web Link")
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Simulación API -> App Link
        Button(onClick = {
            val urlFromApi = "appdavid://applinks/999"
            onNavigateToApp(urlFromApi)
        }) {
            Text("Probar App Link")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // URL externa (Simulada de tu API)
                // En un caso real, esta URL de Stripe al finalizar redirigiría a:
                val urlExterna = "https://www.eneba.com/store/games"

                // Intent para abrir el navegador (CONCEPTO: Intent Implícito)
                val intent = Intent(Intent.ACTION_VIEW, urlExterna.toUri())
                context.startActivity(intent)
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("Ir a pagar/externo (Sale de la App)")
        }
    }
}