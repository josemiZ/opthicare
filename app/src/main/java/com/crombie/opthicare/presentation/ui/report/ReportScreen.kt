package com.crombie.opthicare.presentation.ui.report

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.crombie.opthicare.presentation.ui.navigation.PatientUI
import com.crombie.opthicare.presentation.ui.testselection.TestResult
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReportScreen(
    patientUI: PatientUI,
    testResult: TestResult
) {
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    val currentDate = sdf.format(Date())
    Column(modifier = Modifier.fillMaxSize()) {
        PatientInfoSection(
            name = patientUI.name,
            lastName = patientUI.lastName,
            gender = patientUI.gender,
            id = patientUI.documentNumber ?: "",
            age = patientUI.age,
            date = currentDate
        )
        Row(horizontalArrangement = Arrangement.SpaceBetween) {
            VisualAcuitySection(
                right = testResult.visualAcuity?.rightEye?.accuracy.orEmpty(),
                left = testResult.visualAcuity?.leftEye?.accuracy.orEmpty(),
                modifier = Modifier.weight(1f)
            )
            ColorBlindnessSection(
                errorPercentage = testResult.colorBlindness?.errorPercentage ?: 0,
                modifier = Modifier.weight(1f)
            )
        }
        testResult.macula?.let { MacularVisionSection(it) }
        //VisualFieldSection()
    }
}