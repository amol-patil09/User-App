package com.example.userlist.userlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.data.di.IoDispatcher
import com.example.core.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.core.domain.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    fun fetchUsers() {
        viewModelScope.launch(ioDispatcher) {
            _uiState.value = UserUiState.Loading
            when (val result = getUsersUseCase.invoke()) {
                is Result.Success -> {
                    _uiState.value = UserUiState.Success(result.data)
                }

                is Result.Error -> {
                    _uiState.value = UserUiState.Error(
                        result.exception.message ?: "Something went wrong"
                    )
                }
            }
        }
    }
}