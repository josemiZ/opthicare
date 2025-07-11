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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.crombie.opthicare.R

@Composable
fun AdminScreen(viewModel: AdminViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState

    val showDatePicker by viewModel.showDatePicker

    if (showDatePicker) {
        DatePickerDialog(
            onDateSelected = { day, month, year ->
                viewModel.saveDate(day, month, year)
            },
            onDismiss = {
                viewModel.hidePickerDialog()
            }
        )
    }

    when (uiState) {
        is AdminUiState.Loading -> Box(
            Modifier.fillMaxSize(),
            Alignment.Center
        ) { CircularProgressIndicator() }

        is AdminUiState.AwaitingPassword -> AdminValidationStep(
            title = stringResource(R.string.admin_access),
            onConfirm = { viewModel.verifyPassword(it) },
            onCancel = {}
        )

        is AdminUiState.ShowLicense -> {
            val state = uiState as AdminUiState.ShowLicense
            LicenseDetailScreen(
                licenseDate = state.expiryDate,
                onRenewClick = { viewModel.requestPasswordForCreation() }
            )
        }

        is AdminUiState.LicenseNotFound -> Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                stringResource(R.string.there_is_no_active_license),
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = { viewModel.requestPasswordForCreation() }) {
                Text(stringResource(R.string.create_new_license))
            }
        }

        is AdminUiState.InvalidPassword -> AdminValidationStep(
            title = stringResource(R.string.invalid_password_try_again),
            onConfirm = { viewModel.verifyPassword(it) },
            onCancel = {}
        )

        is AdminUiState.ShowUpdateLicense -> {
            val state = uiState as AdminUiState.ShowUpdateLicense
            LicenseUpdateStep(
                currentDate = state.currentDate,
                selectedDate = state.newDate,
                onSelectDateClick = { viewModel.requestShowPickerDialog() },
                onSave = { viewModel.createLicense(state.newDate) }
            )
        }

        is AdminUiState.UpdateSuccess -> LicenseUpdateSuccess(
            newDate = (uiState as AdminUiState.UpdateSuccess).newDate
        ) { viewModel.checkLicense() }
    }
}