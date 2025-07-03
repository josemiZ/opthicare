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
            testResult.visualAcuity?.let {
                VisualAcuitySection(
                    right = it.rightEye.accuracy,
                    left = it.leftEye.accuracy,
                    modifier = Modifier.weight(1f)
                )
            }
            testResult.colorBlindness?.let {
                ColorBlindnessSection(
                    errorPercentage = it.errorPercentage,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        testResult.macula?.let { MacularVisionSection(it) }
        //VisualFieldSection()
    }
}