package com.crombie.opthicare.presentation.ui.configuration.createlicense

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R

@Composable
fun LicenseCreationView(
    createLicense: (Int, Int, Int) -> Boolean,
    modifier: Modifier = Modifier
) {
    var day by remember { mutableStateOf("") }
    var month by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var showSuccess by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        Text(stringResource(id = R.string.create_license), fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = day,
            onValueChange = { day = it },
            label = { Text(stringResource(R.string.day)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        OutlinedTextField(
            value = month,
            onValueChange = { month = it },
            label = { Text(stringResource(R.string.month)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        OutlinedTextField(
            value = year,
            onValueChange = { year = it },
            label = { Text(stringResource(R.string.year)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(Modifier.height(12.dp))

        Button(onClick = {
            val success = createLicense(
                day.toIntOrNull() ?: 0,
                month.toIntOrNull() ?: 0,
                year.toIntOrNull() ?: 0
            )
            showSuccess = success
        }) {
            Text(text = stringResource(R.string.save_license))
        }

        if (showSuccess) {
            Text(
                stringResource(R.string.license_successfully_created),
                color = Color.Green,
                fontWeight = FontWeight.Medium
            )
        }
    }
}