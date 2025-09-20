package dev.aaron.appue.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navcontroller: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize() // Ocupa todo el espacio disponible
            .padding(16.dp), // Un poco de padding general
        verticalArrangement = Arrangement.Center, // Centra el contenido verticalmente
        horizontalAlignment = Alignment.CenterHorizontally // Centra el contenido horizontalmente
    ) {
        Text(
            text = "¡Bienvenido/a a AppUE!",
            style = MaterialTheme.typography.headlineMedium // Un estilo de texto prominente
        )
        Spacer(modifier = Modifier.height(16.dp)) // Espacio entre el texto y el botón
        Text(
            text = "Nos alegra tenerte aquí.",
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(32.dp)) // Más espacio antes del botón

        Button(onClick = {
            navcontroller.navigate("login")
        },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Regresar")
        }


    }
}


