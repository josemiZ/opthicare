package com.crombie.opthicare.data.local.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Doctor(
    @PrimaryKey val uid: Int,
    @ColumnInfo("name") val name: String,
    @ColumnInfo("clinic") val clinic: String
)
