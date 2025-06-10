package com.crombie.opthicare.presentation.utils

import androidx.annotation.StringRes
import com.crombie.opthicare.R

enum class LanguageOption(@StringRes val labelResId: Int, val mqttValue: String) {
    ENGLISH(R.string.language_english, "EN_"),
    SPANISH(R.string.language_spanish, "SP_"),
    PORTUGUESE(R.string.language_portuguese, "PT_"),
    ITALIAN(R.string.language_italian, "IT_"),
    FRENCH(R.string.language_french, "FR_")
}