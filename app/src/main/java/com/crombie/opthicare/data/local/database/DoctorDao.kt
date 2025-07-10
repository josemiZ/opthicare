package com.crombie.opthicare.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface DoctorDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(doctor: Doctor): Long

    @Transaction
    suspend fun insertDoctor(name: String, clinic: String): Long {
        return insert(Doctor(uid = 1, name = name, clinic = clinic))
    }

    @Query("SELECT * FROM Doctor WHERE uid = 1 LIMIT 1")
    suspend fun getDoctor(): Doctor?

    @Query("SELECT * FROM Doctor WHERE uid = 1 LIMIT 1")
    fun getDoctorAsFlow(): Flow<Doctor?>

    @Query("UPDATE Doctor SET name = :name, clinic = :clinic WHERE uid = 1")
    suspend fun updateDoctor(name: String, clinic: String): Int
}