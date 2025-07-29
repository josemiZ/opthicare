package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.model.BrokerConfigModel
import com.crombie.opthicare.domain.model.BrokerStatus
import com.crombie.opthicare.domain.repository.BrokerRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class StartBrokerUseCase @Inject constructor(private val repo: BrokerRepository) {
    suspend operator fun invoke(config: BrokerConfigModel) = repo.start(config)
    fun observeStatus(): StateFlow<BrokerStatus> = repo.status
}