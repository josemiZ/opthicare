package com.crombie.opthicare.presentation.ui.patientdata

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.crombie.opthicare.R
import com.crombie.opthicare.presentation.ui.common.CheckBoxText
import com.crombie.opthicare.presentation.ui.common.RadioButtonText
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.LanguageOption
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun PatientDataView(
    onClick: (String, String, String, Int, String?, String, String, String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {

    var rememberPatient by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var lastName by remember { mutableStateOf(TextFieldValue("")) }
    val genderList = listOf(stringResource(R.string.male), stringResource(R.string.female))
    val (selectedGender, onGenderSelected) = remember { mutableStateOf(genderList[0]) }
    var age by remember { mutableStateOf(TextFieldValue("")) }
    var id by remember { mutableStateOf(TextFieldValue("")) }
    val languageOptions = LanguageOption.entries
    val context = LocalContext.current
    val (selectedLanguage, onLanguageSelected) = remember { mutableStateOf(languageOptions[0]) }
    var refractionLeftEye by remember { mutableStateOf("") }
    var refractionRightEye by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(all = 16.dp)) {
        Text(
            text = stringResource(R.string.patient_header),
            modifier = Modifier.padding(vertical = 8.dp)
        )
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
            value = id,
            onValueChange = { id = it },
            label = { Text(text = stringResource(R.string.document_number_optional)) },
            placeholder = { Text(text = stringResource(R.string.document_number_optional)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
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
        Text(
            text = stringResource(R.string.refraction_register),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        OutlinedTextField(
            value = refractionLeftEye,
            onValueChange = { refractionLeftEye = it },
            label = { Text(text = stringResource(R.string.refraction_left_eye)) },
            placeholder = { Text(text = stringResource(R.string.refraction_left_eye)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        OutlinedTextField(
            value = refractionRightEye,
            onValueChange = { refractionRightEye = it },
            label = { Text(text = stringResource(R.string.refraction_right_eye)) },
            placeholder = { Text(text = stringResource(R.string.refraction_right_eye)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        CheckBoxText(text = stringResource(R.string.remember_patient)) { rememberPatient = it }
        Button(
            onClick = {
                onClick.invoke(
                    name.text,
                    lastName.text,
                    selectedGender,
                    age.text.toInt(),
                    id.text,
                    selectedLanguage.mqttValue,
                    refractionLeftEye,
                    refractionRightEye,
                    rememberPatient
                )
            },
            modifier = Modifier.padding(top = 8.dp),
            enabled = name.text.isNotEmpty() && lastName.text.isNotEmpty() && age.text.isNotEmpty()
                    && refractionLeftEye.isNotEmpty() && refractionRightEye.isNotEmpty()
        ) {
            Text(text = stringResource(R.string.begin_patient_test))
        }
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            PatientDataView(
                onClick = { _, _, _, _, _, _, _, _, _ -> },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(it)
            )
        }
    }
}