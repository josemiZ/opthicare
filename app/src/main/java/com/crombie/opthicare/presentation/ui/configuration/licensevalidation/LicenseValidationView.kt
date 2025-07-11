package com.crombie.opthicare.presentation.ui.configuration.licensevalidation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.LicenseState
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun LicenseValidationView(
    state: LicenseState,
    onCheckLicense: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        onCheckLicense()
    }

    Column(
        modifier = modifier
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

        LicensePeriodCard(state)

        Spacer(Modifier.height(16.dp))

        if (state is LicenseState.Valid && state.daysLeft <= 60) {
            WarningBanner(daysLeft = state.daysLeft)
            Spacer(Modifier.height(16.dp))
        }

        LicenseSupportSection()
    }
}

@Composable
fun LicensePeriodCard(state: LicenseState) {
    val expiration = when (state) {
        is LicenseState.Valid -> state.expirationDate
        is LicenseState.Expired -> state.expirationDate
        is LicenseState.NotFound -> null
    }

    if (expiration != null) {
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0F8)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    stringResource(R.string.license_period),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(4.dp))
                Text(stringResource(R.string.to), color = Color.Gray)
                Text(
                    text = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(expiration),
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
        }
    } else {
        Text(stringResource(R.string.no_valid_license_found), color = Color.Red)
    }
}

@Composable
fun WarningBanner(daysLeft: Int) {
    Card(
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color(0xFFFF9800)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFFF9800))
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.warning),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD84315)
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                stringResource(R.string.license_expired_in_x_days, daysLeft),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun LicenseSupportSection() {
    Column {
        Text(stringResource(R.string.to_update_your_license), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SupportCard(
                icon = Icons.Default.Phone,
                title = stringResource(R.string.phone),
                value = stringResource(R.string.phone_description),
                modifier = Modifier.weight(1f)
            )
            SupportCard(
                icon = Icons.Default.Email,
                title = stringResource(R.string.email),
                value = stringResource(R.string.email_description),
                modifier = Modifier.weight(1f)
            )
            SupportCard(
                icon = Icons.Default.LocationOn,
                title = stringResource(R.string.website),
                value = stringResource(R.string.website_description),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun SupportCard(icon: ImageVector, title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0F8)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF0F2C5C))
            Spacer(Modifier.height(4.dp))
            Text(title, fontSize = 12.sp, color = Color.Gray)
            Text(value, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}