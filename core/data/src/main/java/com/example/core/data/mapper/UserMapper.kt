package com.example.core.data.mapper

import com.example.core.data.dto.UserDto
import com.example.core.domain.model.User

object UserMapper {

    fun toDomain(userDto: UserDto): User {
        return User(
            id = userDto.id,
            name = userDto.name,
            company = userDto.company,
            username = userDto.username,
            email = userDto.email,
            address = userDto.address,
            zip = userDto.zip,
            state = userDto.state,
            country = userDto.country,
            phone = userDto.phone,
            photo = userDto.photo
        )
    }

    fun toDomainList(responses: List<UserDto>): List<User> {
        return responses.map { toDomain(it) }
    }
}