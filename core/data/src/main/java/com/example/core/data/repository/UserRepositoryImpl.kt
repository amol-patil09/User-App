package com.example.core.data.repository

import com.example.core.data.api.UserApi
import com.example.core.data.mapper.UserMapper
import com.example.core.domain.model.User
import com.example.core.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val api: UserApi) : UserRepository {

    private var cachedUsers: List<User>? = null

    override suspend fun getUsers(): List<User> {
        if (cachedUsers == null) {
            val response = api.getUsers()
            cachedUsers = UserMapper.toDomainList(response)
        }
        return cachedUsers ?: emptyList()
    }

    override suspend fun getUserById(id: Int): User? {
        val users = cachedUsers
        return users?.find { it.id == id }
    }
}