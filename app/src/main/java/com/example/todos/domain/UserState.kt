package com.example.todos.domain

import com.example.todos.data.model.Todo
import com.example.todos.data.model.User

sealed class UserState {
    object Loading : UserState()

    data class UserList(val users: List<User>) : UserState()

    data class TodoList(
        val userName: String,
        val todos: List<Todo>
    ) : UserState()

    data class Error(val message: String) : UserState()
}
