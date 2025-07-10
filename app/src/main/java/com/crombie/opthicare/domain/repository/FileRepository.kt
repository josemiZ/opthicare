package com.crombie.opthicare.domain.repository

import java.io.File

interface FileRepository {
    suspend fun uploadFile(remotePath: String, file: File): Boolean
    suspend fun saveFileToPending(file: File): Boolean
    suspend fun getPendingFiles(): List<File>
    suspend fun deletePendingFile(file: File): Boolean
    fun isNetworkAvailable(): Boolean
}