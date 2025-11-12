
package com.example.userdetails

import com.example.core.domain.model.User
import com.example.core.domain.usecase.GetUserByIdUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class UserDetailsViewModelTest {

    private val getUserByIdUseCase: GetUserByIdUseCase = mock()
    private lateinit var viewModel: UserDetailsViewModel
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        viewModel = UserDetailsViewModel(getUserByIdUseCase)
    }

    @Test
    fun `getUserById updates state`() = runTest {
        val user = User(7, "Name", "Company", "username", "email", "addr", "zip", "state", "country", "phone", "photo")
        whenever(getUserByIdUseCase.invoke(7)).thenReturn(user)

        viewModel.getUserById(7)
        dispatcher.scheduler.advanceUntilIdle()

        val stateUser = viewModel.user.value
        assertNotNull(stateUser)
        assertEquals(7, stateUser?.id)
        assertEquals("Name", stateUser?.name)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}
