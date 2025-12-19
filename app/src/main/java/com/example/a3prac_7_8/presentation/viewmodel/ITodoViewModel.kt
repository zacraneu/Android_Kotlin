package com.example.a3prac_7_8.presentation.viewmodel
import com.example.a3prac_7_8.domain.model.TodoItem
import kotlinx.coroutines.flow.StateFlow

interface ITodoViewModel {
    val todos: StateFlow<List<TodoItem>>
    fun toggleTodo(id: Int)
}