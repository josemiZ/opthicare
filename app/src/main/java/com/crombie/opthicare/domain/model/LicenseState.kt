package com.crombie.opthicare.domain.model

import java.util.Date

sealed class LicenseState {
    data class Valid(val expirationDate: Date, val daysLeft: Int) : LicenseState()
    data class Expired(val expirationDate: Date) : LicenseState()
    data object NotFound : LicenseState()
}