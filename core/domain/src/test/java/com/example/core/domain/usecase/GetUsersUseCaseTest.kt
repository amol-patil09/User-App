
package com.example.core.domain.usecase

import com.example.core.domain.model.User
import com.example.core.domain.repository.UserRepository
import com.example.core.domain.util.Result
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class GetUsersUseCaseTest {

    private val repository: UserRepository = mock()
    private lateinit var useCase: GetUsersUseCase

    @Before
    fun setUp() {
        useCase = GetUsersUseCase(repository)
    }

    @Test
    fun `invoke returns success when repository succeeds`() = runTest {
        val users = listOf(User(1, "Name", "Company", "username", "email", "addr", "zip", "state", "country", "phone", "photo"))
        whenever(repository.getUsers()).thenReturn(users)

        val result = useCase.invoke()
        assertTrue(result is Result.Success)
        val data = (result as Result.Success).data
        assertEquals(1, data.size)
        assertEquals("Name", data[0].name)
    }
}
