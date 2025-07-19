package com.crombie.opthicare.data.local.datastore

import io.moquette.broker.security.IAuthenticator
import javax.inject.Inject

class InMemoryAuthenticator @Inject constructor() : IAuthenticator {
    private val users = mutableMapOf<String, String>()

    fun addUser(username: String, password: String) { users[username] = password }
    fun updateUser(username: String, password: String) { users[username] = password }

    override fun checkValid(clientId: String?, username: String?, password: ByteArray?): Boolean {
        return users[username] == password?.toString(Charsets.UTF_8)
    }
}