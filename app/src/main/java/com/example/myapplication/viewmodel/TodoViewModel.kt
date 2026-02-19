package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.myapplication.data.model.repository.TodoRepository

class TodoViewModel(repository1: TodoRepository) : ViewModel() {

    private val repository = TodoRepository()

    val todos = repository.getTodos().cachedIn(viewModelScope)
}
