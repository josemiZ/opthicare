package com.crombie.opthicare.presentation.ui.report

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.usecase.FileUploadUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val fileUploadUseCase: FileUploadUseCase
) : ViewModel() {

    fun uploadFile(file: File) {
        viewModelScope.launch(Dispatchers.IO) {
            fileUploadUseCase.uploadOrStore("/reports/${file.name}", file)
        }
    }

    fun retryPendingUploads() {
        viewModelScope.launch(Dispatchers.IO) {
            fileUploadUseCase.processPendingUploads("/reports")
        }
    }
}