package com.crombie.opthicare.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.crombie.opthicare.data.remote.FtpClient
import com.crombie.opthicare.domain.repository.FileRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

class FileRepositoryImpl @Inject constructor(
    private val ftpClient: FtpClient,
    @ApplicationContext private val context: Context
) : FileRepository {

    private val pendingDir = File(context.filesDir, "pending_uploads").apply { mkdirs() }

    override fun isNetworkAvailable(): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val currentNetwork = connectivityManager.activeNetwork
            ?: return false // No active network
        val capabilities = connectivityManager.getNetworkCapabilities(currentNetwork)
        return capabilities != null &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    override suspend fun uploadFile(remotePath: String, file: File): Boolean {
        return try {
            if (isNetworkAvailable()) {
                ftpClient.upload(remotePath, file)
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun saveFileToPending(file: File): Boolean {
        return try {
            file.copyTo(File(pendingDir, file.name), overwrite = true)
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun getPendingFiles(): List<File> {
        return pendingDir.listFiles()?.toList() ?: emptyList()
    }

    override suspend fun deletePendingFile(file: File): Boolean {
        return file.delete()
    }
}
