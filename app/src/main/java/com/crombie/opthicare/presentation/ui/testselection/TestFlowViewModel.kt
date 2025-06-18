package com.crombie.opthicare.presentation.ui.testselection

import androidx.lifecycle.viewModelScope
import com.crombie.opthicare.domain.usecase.MqttUseCase
import com.crombie.opthicare.presentation.utils.BaseViewModel
import com.crombie.opthicare.presentation.utils.parseOrDefault
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TestFlowViewModel @Inject constructor(
    private val mqttUseCase: MqttUseCase
) : BaseViewModel() {

    private val _selectedTestType = MutableStateFlow<TestType?>(null)
    val selectedTestType: StateFlow<TestType?> = _selectedTestType

    private val _completedTests = MutableStateFlow<List<TestType>>(emptyList())
    val completedTests: StateFlow<List<TestType>> = _completedTests

    private val _testResult = MutableStateFlow<TestResult?>(null)
    val testResult: StateFlow<TestResult?> = _testResult

    fun subscribe() {
        viewModelScope.launch {
            if (!mqttUseCase.isClientConnected()) {
                mqttUseCase.connect()
            }
            mqttUseCase.subscribe("test/finish").collect { message ->
                val result = parseOrDefault(message, TestResult())
                _testResult.value = result
                _completedTests.value = result.getCompletedTestTypes()
            }
        }
    }

    fun selectTest(testType: TestType) {
        _selectedTestType.value = testType
    }

    fun publishTest(testType: TestType) {
        val testIndex = TestType.entries.indexOf(testType)
        val payload = """{ "testSelected": $testIndex }"""
        viewModelScope.launch {
            if (!mqttUseCase.isClientConnected()) {
                mqttUseCase.connect()
            }
            mqttUseCase.publish("tests", payload)
        }
    }

    fun reset() {
        _testResult.value = null
    }
}