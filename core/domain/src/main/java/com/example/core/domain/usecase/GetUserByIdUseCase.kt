package com.example.core.domain.usecase

import com.example.core.domain.repository.UserRepository
import javax.inject.Inject

class GetUserByIdUseCase @Inject constructor(private val repository: UserRepository) {
    suspend operator fun invoke(id: Int) = repository.getUserById(id)
}