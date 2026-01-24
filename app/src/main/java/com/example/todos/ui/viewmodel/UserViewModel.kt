package com.example.todos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todos.data.repository.UserRepository
import com.example.todos.domain.UserState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _userState = MutableStateFlow<UserState>(UserState.Loading)
    val userState: StateFlow<UserState> = _userState.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _userState.value = UserState.Loading

            val result = repository.getUsers()

            result.onSuccess { users ->

                // 🔽 Isang user lang papalitan (example: user na may id = 1)
                val editedUsers = users.map { user ->
                    if (user.id == 1) {
                        user.copy(
                            name = "RHYVAC LAWRENCE HASSAN",
                            email = "RHYVAC@gmail.com"
                        )
                    } else {
                        user
                    }
                }

                _userState.value = UserState.UserList(editedUsers)

            }.onFailure { error ->
                _userState.value = UserState.Error(
                    error.message ?: "Failed to load users"
                )
            }
        }
    }

    fun loadTodos(userId: Int, userName: String) {
        viewModelScope.launch {
            _userState.value = UserState.Loading

            val result = repository.getTodosByUser(userId)

            result.onSuccess { todos ->
                _userState.value = UserState.TodoList(userName, todos)
            }.onFailure { error ->
                _userState.value = UserState.Error(
                    error.message ?: "Failed to load todos"
                )
            }
        }
    }
}
