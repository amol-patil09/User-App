package com.example.core.domain.usecase

import com.example.core.domain.model.User
import com.example.core.domain.repository.UserRepository
import com.example.core.domain.util.Result
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(private val repository: UserRepository) {
    suspend operator fun invoke(): Result<List<User>> {
        return try {
            val users = repository.getUsers()
            Result.Success(users)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}
