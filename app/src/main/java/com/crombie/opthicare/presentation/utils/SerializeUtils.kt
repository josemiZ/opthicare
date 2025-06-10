package com.crombie.opthicare.presentation.utils

import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.CalibrationStatus
import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.CalibrationStatusMessage
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun buildCalibrationStatusMessage(status: CalibrationStatus): String {
    val message = CalibrationStatusMessage(status)
    return Json.encodeToString(message)
}