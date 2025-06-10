package com.crombie.opthicare.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Doctor::class, Patient::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun doctorDao(): DoctorDao

    abstract fun patientDao(): PatientDao
}