package com.crombie.opthicare.presentation.ui.configuration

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
fun AdminConfigurationView(modifier: Modifier = Modifier) {

    var host by remember { mutableStateOf(TextFieldValue("")) }
    var user by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var directory by remember { mutableStateOf(TextFieldValue("")) }
    val isButtonEnabled = host.text.isNotBlank()
            && user.text.isNotBlank()
            && password.text.isNotBlank()
            && directory.text.isNotBlank()

    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = stringResource(R.string.ftp_configuration),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        OutlinedTextField(
            value = host,
            onValueChange = { host = it },
            label = { Text(text = stringResource(R.string.host)) },
            placeholder = { Text(text = stringResource(R.string.host)) }
        )
        OutlinedTextField(
            value = user,
            onValueChange = { user = it },
            label = { Text(text = stringResource(R.string.user)) },
            placeholder = { Text(text = stringResource(R.string.user)) }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = stringResource(R.string.password)) },
            placeholder = { Text(text = stringResource(R.string.password)) }
        )
        OutlinedTextField(
            value = directory,
            onValueChange = { directory = it },
            label = { Text(text = stringResource(R.string.directory)) },
            placeholder = { Text(text = stringResource(R.string.directory)) }
        )
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier.padding(top = 8.dp),
            enabled = isButtonEnabled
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
            AdminConfigurationView(modifier = Modifier.padding(it))
        }
    }
}