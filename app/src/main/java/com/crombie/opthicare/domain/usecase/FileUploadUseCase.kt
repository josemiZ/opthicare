package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.FileRepository
import java.io.File
import javax.inject.Inject

class FileUploadUseCase @Inject constructor(
    private val repository: FileRepository
) {

    suspend fun uploadOrStore(remotePath: String, file: File) {
        val success = repository.uploadFile(remotePath, file)
        if (!success) repository.saveFileToPending(file)
    }

    suspend fun processPendingUploads(remoteBasePath: String) {
        if (!repository.isNetworkAvailable()) return

        repository.getPendingFiles().forEach { pendingFile ->
            val success = repository.uploadFile("$remoteBasePath/${pendingFile.name}", pendingFile)
            if (success) repository.deletePendingFile(pendingFile)
        }
    }
}