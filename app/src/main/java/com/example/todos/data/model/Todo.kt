package com.example.todos.data.model


data class Todo(
    val id: Int,
    val userId: Int,
    val title: String,
    val completed: Boolean
)
