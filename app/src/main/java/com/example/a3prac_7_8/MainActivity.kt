package com.example.a3prac_7_8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.a3prac_7_8.data.local.TodoJsonDataSource
import com.example.a3prac_7_8.data.repository.TodoRepositoryImpl
import com.example.a3prac_7_8.domain.usecase.GetTodosUseCase
import com.example.a3prac_7_8.domain.usecase.ToggleTodoUseCase
import com.example.a3prac_7_8.presentation.viewmodel.TodoViewModel
import com.example.a3prac_7_8.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataSource = TodoJsonDataSource(this)
        val repository = TodoRepositoryImpl(dataSource)
        val getTodos = GetTodosUseCase(repository)
        val toggleTodo = ToggleTodoUseCase(repository)
        val viewModel = TodoViewModel(getTodos, toggleTodo)
        setContent {
            AppNavGraph(viewModel)
        }
    }
}