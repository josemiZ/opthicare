package com.crombie.opthicare.presentation.ui.admin

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.LicenseState
import com.crombie.opthicare.presentation.ui.configuration.licensevalidation.LicensePeriodCard
import com.crombie.opthicare.presentation.ui.configuration.licensevalidation.LicenseSupportSection
import com.crombie.opthicare.presentation.ui.configuration.licensevalidation.WarningBanner
import java.util.Date
import java.util.concurrent.TimeUnit


@Composable
fun LicenseDetailScreen(
    licenseDate: Date,
    onRenewClick: () -> Unit
) {
    val daysLeft = remember(licenseDate) {
        val today = Date()
        val diffMillis = licenseDate.time - today.time
        TimeUnit.MILLISECONDS.toDays(diffMillis).toInt()
    }

    val state = LicenseState.Valid(licenseDate, daysLeft)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.license),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F2C5C),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(24.dp))

        LicensePeriodCard(state = state)

        Spacer(Modifier.height(16.dp))

        if (daysLeft <= 60) {
            WarningBanner(daysLeft = daysLeft)
            Spacer(Modifier.height(16.dp))
        }

        LicenseSupportSection()

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = onRenewClick,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(stringResource(R.string.renew_license))
        }
    }
}