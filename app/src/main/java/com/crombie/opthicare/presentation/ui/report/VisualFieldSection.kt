package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VisualFieldSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("CAMPO VISUAL", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("Patrón de puntos: 24-2")
        Text("Tipo de estímulo: Luz blanca")
        Text("Tamaño del estímulo: III")
        Spacer(Modifier.height(8.dp))
        Text("OJO IZQUIERDO: Aquí va información")
        Text("OJO DERECHO: Aquí va información")
    }
}