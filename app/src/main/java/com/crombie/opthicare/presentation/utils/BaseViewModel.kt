package com.crombie.opthicare.presentation.utils

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import java.io.IOException

abstract class BaseViewModel: ViewModel() {
    private var fetchJob: Job? = null

    fun fetchJob(job: suspend () -> Unit, onError: suspend (String) -> Unit) {
        fetchJob?.cancel()
        fetchJob = viewModelScope.launch {
            try {
                job.invoke()
            } catch (io: IOException) {
                onError.invoke(io.message.orEmpty())
            }
        }
    }
}