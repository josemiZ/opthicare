package com.crombie.opthicare.domain.model

data class PatientModel(
    val name: String,
    val lastName: String,
    val gender: String,
    val age: Int,
    val documentNumber: String?,
    val language: String,
    val leftEye: Double,
    val rightEye: Double,
)