package com.crombie.opthicare.presentation.ui.doctordata

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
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
import com.crombie.opthicare.presentation.ui.common.CommonButton
import com.crombie.opthicare.presentation.ui.common.CommonTextField
import com.crombie.opthicare.presentation.ui.theme.OpthiCareTheme
import com.crombie.opthicare.presentation.utils.ThemePreview

@Composable
fun DoctorDataView(
    modifier: Modifier = Modifier,
    onContinueClicked: (String, String) -> Unit = { _,_ -> }
) {

    var name by remember { mutableStateOf(TextFieldValue("")) }
    var clinic by remember { mutableStateOf(TextFieldValue("")) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = stringResource(R.string.doctor_header),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        CommonTextField(value = name, placeholder = stringResource(R.string.doctor_name)) { name = it }
        CommonTextField(value = clinic, placeholder = stringResource(R.string.clinic_name)) { clinic = it }
        CommonButton(
            text = stringResource(R.string.continue_label),
            isEnable = name.text.isNotBlank() && clinic.text.isNotBlank(),
            modifier = Modifier.padding(top = 8.dp),
            onClick = { onContinueClicked.invoke(name.text, clinic.text) },
        )
    }
}

@ThemePreview
@Composable
private fun Preview() {
    OpthiCareTheme {
        Scaffold {
            DoctorDataView(modifier = Modifier.padding(it))
        }
    }
}