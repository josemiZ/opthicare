package com.crombie.opthicare.presentation.ui.configuration.doctor

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun DoctorConfigurationView(
    doctorName: String,
    clinicName: String,
    modifier: Modifier = Modifier,
    onSaveChanges: (String, String) -> Unit = { _,_ -> },
) {

    var name by remember { mutableStateOf(TextFieldValue(doctorName)) }
    var clinic by remember { mutableStateOf(TextFieldValue(clinicName)) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = stringResource(R.string.doctor_header),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(text = stringResource(R.string.doctor_name)) },
            placeholder = { Text(text = stringResource(R.string.doctor_name)) }
        )
        OutlinedTextField(
            value = clinic,
            onValueChange = { clinic = it },
            label = { Text(text = stringResource(R.string.clinic_name)) },
            placeholder = { Text(text = stringResource(R.string.clinic_name)) }
        )
        Button(
            onClick = { onSaveChanges.invoke(name.text, clinic.text) },
            modifier = Modifier.padding(top = 8.dp),
            enabled = name.text.isNotBlank() && clinic.text.isNotBlank()
        ) {
            Text(text = stringResource(R.string.save))
        }
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            DoctorConfigurationView(
                doctorName = "Miguel Zea",
                clinicName = "St. Louis Clinic",
                modifier = Modifier.padding(it)
            )
        }
    }
}