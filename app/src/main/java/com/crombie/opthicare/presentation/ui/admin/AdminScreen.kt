package com.crombie.opthicare.presentation.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun AdminScreen(viewModel: AdminViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState

    when (uiState) {
        is AdminUiState.Loading -> Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }

        is AdminUiState.AwaitingPassword -> AdminPasswordDialog(
            title = "Acceso de Administrador",
            onConfirm = { viewModel.verifyPassword(it) },
            onCancel = {}
        )

        is AdminUiState.ShowLicense -> {
            val state = uiState as AdminUiState.ShowLicense
            LicenseDetailScreen(
                licenseDate = state.expiryDate,
                onRenewClick = { viewModel.requestPasswordAgain() }
            )
        }

        is AdminUiState.LicenseNotFound -> Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("No se encontró una licencia activa.", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))
            Button(onClick = { viewModel.requestPasswordForCreation() }) {
                Text("Crear nueva licencia")
            }
        }

        is AdminUiState.ShowDatePicker -> DatePickerDialog(
            onDateSelected = { day, month, year -> viewModel.createLicense(day, month, year) },
            onDismiss = {}
        )

        is AdminUiState.InvalidPassword -> AdminPasswordDialog(
            title = "Contraseña incorrecta. Inténtelo de nuevo.",
            onConfirm = { viewModel.verifyPassword(it) },
            onCancel = {}
        )
    }
}