package com.crombie.opthicare.presentation.ui.doctordata

import com.crombie.opthicare.domain.usecase.SaveDoctorDataUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

@HiltViewModel
class DoctorDataViewModel @Inject constructor(
    private val saveDoctorDataUseCase: SaveDoctorDataUseCase,
) : BaseViewModel() {

    private val _navigationEvent = MutableSharedFlow<NavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun saveDoctorData(name: String, clinic: String) {
        fetchJob(
            job = {
                saveDoctorDataUseCase.invoke(name, clinic)
                _navigationEvent.emit(NavigationEvent.GoToVrConnection)
            }, onError = {

            }
        )
    }

    sealed class NavigationEvent {
        data object GoToVrConnection : NavigationEvent()
    }
}