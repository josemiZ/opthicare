package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.BrokerRepository
import javax.inject.Inject

class StopBrokerUseCase @Inject constructor(private val repo: BrokerRepository) {
    suspend operator fun invoke() = repo.stop()
}