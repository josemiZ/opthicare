package com.crombie.opthicare.domain.model

sealed class LicenseState {
    data object Valid : LicenseState()
    data object Expired : LicenseState()
    data object NotFound : LicenseState()
}