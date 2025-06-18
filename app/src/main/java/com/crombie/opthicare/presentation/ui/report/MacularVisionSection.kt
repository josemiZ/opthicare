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
fun MacularVisionSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("VISIÓN MACULAR", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("Ojo Derecho: No se detecta deformación en la mácula")
        Text("Ojo Izquierdo: No se detecta deformación en la mácula")
    }
}