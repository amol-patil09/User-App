package com.example.userdetails

import com.example.core.domain.model.User
import com.example.core.domain.usecase.GetUserByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.launch

@HiltViewModel
class UserDetailsViewModel @Inject constructor(private val getUserByIdUseCase: GetUserByIdUseCase) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    fun getUserById(id: Int) {
        viewModelScope.launch {
            val user = getUserByIdUseCase.invoke(id)
            _user.value = user
        }
    }
}