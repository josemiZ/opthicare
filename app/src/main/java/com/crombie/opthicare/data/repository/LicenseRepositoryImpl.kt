package com.crombie.opthicare.data.repository

import android.content.Context
import android.util.Log
import com.crombie.opthicare.data.utils.CryptoUtils
import com.crombie.opthicare.domain.repository.LicenseRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.util.Calendar
import java.util.Date
import javax.inject.Inject

class LicenseRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
): LicenseRepository {

    private val key = "1234567890123456".toByteArray()
    private val iv = "6543210987654321".toByteArray()

    override fun getLicenseData(): Date? {
        val file = File(context.filesDir, "licence.csv")
        if (!file.exists()) return null

        val encrypted = file.readText()
        val decrypted = CryptoUtils.decrypt(encrypted, key, iv)
        val parts = decrypted.split(",")

        return if (parts.size >= 3) {
            val day = parts[0].toInt()
            val month = parts[1].toInt()
            val year = parts[2].toInt()
            Calendar.getInstance().apply {
                set(year, month - 1, day)
            }.time
        } else {
            null
        }
    }

    override fun createLicenseFile(day: Int, month: Int, year: Int): Boolean {
        return try {
            val licenseText = "$day,$month,$year"
            val encryptedText = CryptoUtils.encrypt(licenseText, key, iv)

            val file = File(context.filesDir, "licence.csv")
            file.writeText(encryptedText)
            true
        } catch (e: Exception) {
            Log.e("LicenseRepository", "Error creating license file", e)
            false
        }
    }
}