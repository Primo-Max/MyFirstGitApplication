package com.example.todos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todos.domain.UserState
import com.example.todos.ui.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: UserViewModel = viewModel()
) {
    val uiState by viewModel.userState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Group,
                            contentDescription = "Users"
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("JSONPlaceholder Users")
                    }
                }
            )
        }
    ) { paddingValues ->

        when (val state = uiState) {

            is UserState.Loading -> {
                LoadingScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is UserState.UserList -> {
                UserListScreen(
                    users = state.users,
                    onUserClick = { user ->
                        viewModel.loadTodos(user.id, user.name)
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is UserState.TodoList -> {
                TodoScreen(
                    userName = state.userName,
                    todos = state.todos,
                    onBack = { viewModel.loadUsers() }
                )
            }

            is UserState.Error -> {
                ErrorScreen(
                    message = state.message,
                    onRetry = { viewModel.loadUsers() },
                    onBack = { viewModel.loadUsers() },   // ✅ Back button
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }
        }
    }
}
