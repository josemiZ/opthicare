package com.crombie.opthicare.domain.model

import java.util.Date

sealed class LicenseState(val licenseDate: Date?) {
    data class Valid(val date: Date) : LicenseState(date)
    data class Expired(val date: Date) : LicenseState(date)
    data object NotFound : LicenseState(null)
}