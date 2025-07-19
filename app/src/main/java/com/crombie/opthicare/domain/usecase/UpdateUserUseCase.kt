package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.data.local.datastore.InMemoryAuthenticator
import javax.inject.Inject

class UpdateUserUseCase @Inject constructor(private val auth: InMemoryAuthenticator) {
    operator fun invoke(user: String, pass: String) = auth.updateUser(user, pass)
}