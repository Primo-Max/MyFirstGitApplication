package com.example.todos.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todos.domain.UserState
import com.example.todos.ui.viewmodel.UserViewModel

@Composable
fun MainScreen(
    viewModel: UserViewModel = viewModel()
) {
    val uiState by viewModel.userState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // Inalis natin ang Scaffold dito dahil ang UserListWithBack at TodoScreen
    // ay may sariling Scaffold/TopAppBar na para hindi mag-doble ang header.

    when (val state = uiState) {
        is UserState.Loading -> {
            LoadingScreen(modifier = Modifier.fillMaxSize())
        }

        is UserState.UserList -> {
            // ✅ Gamitin ang bagong function name: UserListWithBack
            UserListWithBack(
                users = state.users,
                onUserClick = { user ->
                    viewModel.loadTodos(user.id, user.name)
                },
                onBack = {
                    // Dahil ito ang main list, ang back ay mag-e-exit sa app
                    (context as? Activity)?.finish()
                }
            )
        }

        is UserState.TodoList -> {
            TodoScreen(
                userName = state.userName,
                todos = state.todos,
                onBack = { viewModel.loadUsers() } // Babalik sa User List
            )
        }

        is UserState.Error -> {
            ErrorScreen(
                message = state.message,
                onRetry = { viewModel.loadUsers() },
                onBack = { viewModel.loadUsers() },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}