package com.example.core.data.api

import com.example.core.data.dto.UserDto
import com.example.core.domain.model.User
import retrofit2.http.GET

interface UserApi {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}