package com.example.userlist

import com.example.core.domain.model.User
import com.example.core.domain.usecase.GetUsersUseCase
import com.example.userlist.userlist.UserListViewModel
import com.example.userlist.userlist.UserUiState
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import com.example.core.domain.util.Result
import kotlinx.coroutines.test.advanceUntilIdle

@OptIn(ExperimentalCoroutinesApi::class)
class UserListViewModelTest {
    private val getUsersUseCase: GetUsersUseCase = mock()
    private lateinit var viewModel: UserListViewModel
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
        viewModel = UserListViewModel(getUsersUseCase, dispatcher)
    }

    @Test
    fun `fetchUsers emits Success state when usecase returns Success`() = runTest {
        val users = listOf(
            User(
                1,
                "John",
                "Company",
                "username",
                "email@example.com",
                "addr",
                "zip",
                "state",
                "country",
                "phone",
                "photo"
            )
        )
        whenever(getUsersUseCase.invoke()).thenReturn(Result.Success(users))

        viewModel.fetchUsers()
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is UserUiState.Success)
        val successState = state as UserUiState.Success
        assertEquals(1, successState.users.size)
        assertEquals("John", successState.users[0].name)
    }

    @Test
    fun `fetchUsers emits Error state when usecase returns Error`() = runTest {
        val exception = RuntimeException("Network failed")
        whenever(getUsersUseCase.invoke()).thenReturn(Result.Error(exception))

        viewModel.fetchUsers()
        dispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is UserUiState.Error)
        val errorState = state as UserUiState.Error
        assertEquals("Network failed", errorState.message)
    }

    @Test
    fun `fetchUsers emits Loading first`() = runTest {
        whenever(getUsersUseCase.invoke()).thenReturn(Result.Success(emptyList()))

        viewModel.fetchUsers()

        val initial = viewModel.uiState.value
        assertTrue(initial is UserUiState.Loading)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}