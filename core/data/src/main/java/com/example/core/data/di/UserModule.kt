package com.example.core.data.di

import com.example.core.domain.repository.UserRepository
import com.example.core.domain.usecase.GetUsersUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserModule {

    @Provides
    @Singleton
    fun provideGetUsersUseCase(repository: UserRepository) = GetUsersUseCase(repository)

}