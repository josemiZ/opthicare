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
fun VisualAcuitySection(right: String, left: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("AGUDEZA VISUAL", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("OJO DERECHO: $right")
        Text("Valor encontrado")
        Spacer(Modifier.height(4.dp))
        Text("OJO IZQUIERDO: $left")
        Text("Valor encontrado")
        Spacer(Modifier.height(4.dp))
        Text("Valor ideal esperado: 10/10")
        Text("No presenta ceguera")
    }
}