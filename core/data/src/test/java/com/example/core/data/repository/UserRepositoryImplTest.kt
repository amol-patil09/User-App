package com.example.core.data.repository

import com.example.core.data.api.UserApi
import com.example.core.data.dto.UserDto
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class UserRepositoryImplTest {
    private val userApi: UserApi = mock()
    private lateinit var userRepositoryImpl: UserRepositoryImpl

    @Before
    fun setUp() {
        userRepositoryImpl = UserRepositoryImpl(userApi)
    }

    @Test
    fun `getUsers returns mapped domain list`() = runTest {
        val userDto = listOf(
            UserDto(1, "Name", "Company", "username", "email@example.com", "addr", "zip", "state", "country", "phone", "photo")
        )
        whenever(userApi.getUsers()).thenReturn(userDto)

        val users = userRepositoryImpl.getUsers()
        assertNotNull(users)
        assertEquals(1, users.size)
        assertEquals("Name", users[0].name)
    }

    @Test
    fun `getUserById returns user after caching`() = runTest {
        val userDto = listOf(
            UserDto(4, "Answer", "Company", "username", "email@example.com", "addr", "zip", "state", "country", "phone", "photo")
        )
        whenever(userApi.getUsers()).thenReturn(userDto)

        userRepositoryImpl.getUsers()
        val user = userRepositoryImpl.getUserById(4)
        assertNotNull(user)
        assertEquals(4, user?.id)
        assertEquals("Answer", user?.name)
    }
}