
package com.example.core.domain.usecase

import com.example.core.domain.model.User
import com.example.core.domain.repository.UserRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class GetUserByIdUseCaseTest {

    private val userRepository: UserRepository = mock()
    private lateinit var useCase: GetUserByIdUseCase

    @Before
    fun setUp() {
        useCase = GetUserByIdUseCase(userRepository)
    }

    @Test
    fun `invoke returns user when found`() = runTest {
        val user = User(5, "Name", "Company", "username", "email", "addr", "zip", "state", "country", "phone", "photo")
        whenever(userRepository.getUserById(5)).thenReturn(user)

        val result = useCase.invoke(5)
        assertNotNull(result)
        assertEquals(5, result?.id)
        assertEquals("Name", result?.name)
    }
}
