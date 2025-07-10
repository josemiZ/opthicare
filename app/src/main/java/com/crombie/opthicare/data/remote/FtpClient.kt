package com.crombie.opthicare.data.remote

import org.apache.commons.net.ftp.FTP
import org.apache.commons.net.ftp.FTPClient
import java.io.File
import javax.inject.Inject

class FtpClient @Inject constructor(
    private val server: String,
    private val username: String,
    private val password: String,
    private val port: Int = 21
) {
    private val ftp = FTPClient()

    private fun connect(): Boolean {
        ftp.connect(server, port)
        return ftp.login(username, password)
    }

    fun upload(remotePath: String, file: File): Boolean {
        return try {
            if (!ftp.isConnected) connect()
            ftp.enterLocalPassiveMode()
            ftp.setFileType(FTP.BINARY_FILE_TYPE)

            file.inputStream().use { input ->
                ftp.storeFile(remotePath, input)
            }
        } catch (e: Exception) {
            false
        }
    }

    fun download(remotePath: String, localFile: File): Boolean {
        return try {
            if (!ftp.isConnected) connect()
            ftp.enterLocalPassiveMode()
            ftp.setFileType(FTP.BINARY_FILE_TYPE)

            localFile.outputStream().use { output ->
                ftp.retrieveFile(remotePath, output)
            }
        } catch (e: Exception) {
            false
        }
    }
}