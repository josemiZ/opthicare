package com.crombie.opthicare.domain.model

data class PatientModel(
    val id: Int,
    val name: String,
    val lastName: String,
    val gender: String,
    val age: Int,
    val documentNumber: String?,
    val language: String,
)