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
fun PatientInfoSection(
    name: String,
    lastName: String,
    gender: String,
    id: String,
    age: Int,
    date: String
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("PACIENTE", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("Nombre: $name  Apellido: $lastName  Género: $gender")
        Text("Identificación: $id  Edad: $age años  Fecha del examen: $date")
    }
}