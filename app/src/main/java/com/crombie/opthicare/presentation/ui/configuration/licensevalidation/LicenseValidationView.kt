package com.crombie.opthicare.presentation.ui.configuration.licensevalidation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.LicenseState

@Composable
fun LicenseValidationView(
    state: LicenseState,
    checkLicense: () -> Unit,
    onNavigateToCreate: () -> Unit,
    modifier: Modifier = Modifier
) {

    LaunchedEffect(Unit) {
        checkLicense()
    }

    val text = when (state) {
        is LicenseState.Valid -> stringResource(R.string.license_valid)
        is LicenseState.Expired -> stringResource(R.string.license_expired)
        is LicenseState.NotFound -> stringResource(R.string.license_not_found)
    }

    Column(modifier = modifier) {
        Text(
            text = text,
            color = if (state == LicenseState.Valid) Color.Green else Color.Red
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { onNavigateToCreate() }) {
            Text(stringResource(R.string.create_license))
        }
    }
}