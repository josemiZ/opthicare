package com.crombie.opthicare.presentation.utils

import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.CalibrationStatus
import com.crombie.opthicare.presentation.ui.testselection.vrcalibration.CalibrationStatusMessage
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun buildCalibrationStatusMessage(status: CalibrationStatus): String {
    val message = CalibrationStatusMessage(status)
    return Json.encodeToString(message)
}

inline fun <reified T> parseOrDefault(
    jsonString: String,
    defaultValue: T,
    json: Json = Json { ignoreUnknownKeys = true }
): T {
    return try {
        json.decodeFromString<T>(jsonString)
    } catch (e: Exception) {
        defaultValue
    }
}