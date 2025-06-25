package com.crombie.opthicare.presentation.ui.patientdata

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.domain.model.PatientModel
import com.crombie.opthicare.presentation.ui.common.CheckBoxText
import com.crombie.opthicare.presentation.ui.common.RadioButtonText
import com.crombie.opthicare.presentation.ui.common.TopBarView
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.LanguageOption
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun PatientDataView(
    searchResults: List<PatientModel>,
    onClick: (PatientModel, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    searchPatient: (String) -> Unit = {},
) {

    var rememberPatient by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var lastName by remember { mutableStateOf(TextFieldValue("")) }
    val genderList = listOf(stringResource(R.string.male), stringResource(R.string.female))
    val (selectedGender, onGenderSelected) = remember { mutableStateOf(genderList[0]) }
    var age by remember { mutableStateOf(TextFieldValue("")) }
    var document by remember { mutableStateOf(TextFieldValue("")) }
    var id: Int? by remember { mutableStateOf(null) }
    val languageOptions = LanguageOption.entries
    val context = LocalContext.current
    val (selectedLanguage, onLanguageSelected) = remember { mutableStateOf(languageOptions[0]) }

    var showSearchDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(all = 16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.patient_header),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            IconButton(onClick = { showSearchDialog = true }) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = stringResource(R.string.search_patient)
                )
            }
        }
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(text = stringResource(R.string.name)) },
            placeholder = { Text(text = stringResource(R.string.name)) }
        )
        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text(text = stringResource(R.string.lastname)) },
            placeholder = { Text(text = stringResource(R.string.lastname)) }
        )
        Text(
            text = stringResource(id = R.string.gender),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        genderList.forEach {
            RadioButtonText(
                text = it,
                selectedOption = selectedGender,
                onOptionSelected = onGenderSelected
            )
        }
        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text(text = stringResource(R.string.age)) },
            placeholder = { Text(text = stringResource(R.string.age)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        OutlinedTextField(
            value = document,
            onValueChange = { document = it },
            label = { Text(text = stringResource(R.string.document_number_optional)) },
            placeholder = { Text(text = stringResource(R.string.document_number_optional)) },
        )
        Text(
            text = stringResource(id = R.string.select_test_language),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        languageOptions.forEach { option ->
            RadioButtonText(
                text = stringResource(id = option.labelResId),
                selectedOption = stringResource(id = selectedLanguage.labelResId),
                onOptionSelected = { selectedLabel ->
                    val selected = languageOptions.first {
                        context.getString(it.labelResId) == selectedLabel
                    }
                    onLanguageSelected(selected)
                }
            )
        }
        CheckBoxText(
            text = stringResource(R.string.remember_patient),
            isChecked = rememberPatient
        ) { rememberPatient = it }
        Button(
            onClick = {
                onClick.invoke(
                    PatientModel(
                        id ?: 0,
                        name.text,
                        lastName.text,
                        selectedGender,
                        age.text.toInt(),
                        document.text,
                        selectedLanguage.mqttValue
                    ),
                    rememberPatient
                )
            },
            modifier = Modifier.padding(top = 8.dp),
            enabled = name.text.isNotEmpty() && lastName.text.isNotEmpty() && age.text.isNotEmpty()
        ) {
            Text(text = stringResource(R.string.begin_patient_test))
        }
    }

    if (showSearchDialog) {
        SearchPatientDialog(
            onDismiss = { showSearchDialog = false },
            onPatientSelected = { patient ->
                id = patient.id
                name = TextFieldValue(patient.name)
                lastName = TextFieldValue(patient.lastName)
                onGenderSelected(patient.gender)
                age = TextFieldValue(patient.age.toString())
                document = TextFieldValue(patient.documentNumber ?: "")
                onLanguageSelected(languageOptions.firstOrNull {
                    it.mqttValue == patient.language
                } ?: languageOptions[0])
                rememberPatient = true
            },
            patients = searchResults,
            onSearchQueryChange = { searchPatient(it) }
        )
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            TopBarView(
                title = "Patient Form",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(it)
            ) {
                PatientDataView(
                    searchResults = emptyList(),
                    onClick = { _, _ -> },
                    searchPatient = {},
                    modifier = Modifier.width(IntrinsicSize.Min),
                )
            }
        }
    }
}