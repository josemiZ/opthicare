package com.crombie.opthicare.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PatientDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPatient(patient: Patient): Long

    @Query("SELECT * FROM patient ORDER BY id DESC")
    fun getAllPatients(): Flow<List<Patient>>

    @Query("""
    SELECT * FROM patient
    WHERE name LIKE '%' || :query || '%'
       OR lastName LIKE '%' || :query || '%'
       OR documentNumber LIKE '%' || :query || '%'
    ORDER BY id DESC
""")
    suspend fun searchPatients(query: String): List<Patient>
}