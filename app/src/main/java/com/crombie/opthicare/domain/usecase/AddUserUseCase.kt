package com.crombie.opthicare.domain.usecase

import com.crombie.opthicare.data.local.datastore.InMemoryAuthenticator
import javax.inject.Inject

class AddUserUseCase @Inject constructor(private val auth: InMemoryAuthenticator) {
    operator fun invoke(user: String, pass: String) = auth.addUser(user, pass)
}