package com.crombie.opthicare.domain.repository

import java.util.Date

interface LicenseRepository {

    fun getLicenseData(): Date?
    fun createLicenseFile(day: Int, month: Int, year: Int): Boolean
}