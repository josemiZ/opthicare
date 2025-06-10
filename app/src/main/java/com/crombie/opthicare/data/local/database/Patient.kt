package com.crombie.opthicare.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patient")
data class Patient(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val lastName: String,
    val gender: String,
    val age: Int,
    val documentNumber: String?,
    val language: String,
    val leftEye: Double,
    val rightEye: Double
)