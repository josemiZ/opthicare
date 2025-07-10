package com.crombie.opthicare.presentation.ui.configuration.doctor

import com.crombie.opthicare.domain.usecase.GetDoctorDataUseCase
import com.crombie.opthicare.domain.usecase.UpdateDoctorDataUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

@HiltViewModel
class DoctorConfigurationViewModel @Inject constructor(
    private val getDoctorDataUseCase: GetDoctorDataUseCase,
    private val updateDoctorDataUseCase: UpdateDoctorDataUseCase
) : BaseViewModel() {

    private val _navigationEvent = MutableSharedFlow<NavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun getDoctorData() {
        fetchJob(
            job = {
                val doctor = getDoctorDataUseCase.invoke()
                doctor?.let {
                    _navigationEvent.emit(
                        NavigationEvent.ShowDoctor(
                            DoctorUi(
                                it.name,
                                it.clinic
                            )
                        )
                    )
                }
            }, onError = {
                _navigationEvent.emit(NavigationEvent.Error(it))
            })
    }

    fun updateDoctorData(name: String, clinic: String) {
        fetchJob(
            job = {
                val value = updateDoctorDataUseCase.invoke(name, clinic)
                if (value != -1) {
                    _navigationEvent.emit(NavigationEvent.UpdateDoctor)
                }
            }, onError = {
                _navigationEvent.emit(NavigationEvent.Error(it))
            }
        )
    }

    sealed class NavigationEvent {
        data class ShowDoctor(var doctorUi: DoctorUi) : NavigationEvent()
        data class Error(var message: String) : NavigationEvent()
        data object UpdateDoctor : NavigationEvent()
    }
}