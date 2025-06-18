package com.crombie.opthicare.presentation.ui.patientdata

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.PatientModel

@Composable
fun SearchPatientDialog(
    onDismiss: () -> Unit,
    onPatientSelected: (PatientModel) -> Unit,
    patients: List<PatientModel>,
    onSearchQueryChange: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        text = {
            Column {
                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        onSearchQueryChange(it)
                    },
                    label = { Text(stringResource(R.string.search_by_first_name_last_name_or_document_number)) }
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyColumn {
                    items(patients) { patient ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onPatientSelected(patient)
                                    onDismiss()
                                }
                                .padding(8.dp)
                        ) {
                            Text("${patient.name} ${patient.lastName}")
                            Text(stringResource(R.string.document, patient.documentNumber ?: "-"), style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    )
}