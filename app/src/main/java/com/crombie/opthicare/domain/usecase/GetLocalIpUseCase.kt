package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.domain.repository.BrokerRepository
import javax.inject.Inject

class GetLocalIpUseCase @Inject constructor(private val repo: BrokerRepository) {
    operator fun invoke() = repo.getLocalIp()
}