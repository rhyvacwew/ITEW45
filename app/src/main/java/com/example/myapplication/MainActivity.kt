package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.model.repository.TodoRepository
import com.example.myapplication.ui.theme.screen.TodoScreen
import com.example.myapplication.viewmodel.TodoViewModel
import com.example.myapplication.viewmodel.TodoViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = TodoRepository()
        val factory = TodoViewModelFactory(repository)

        val viewModel = ViewModelProvider(this, factory)
            .get(TodoViewModel::class.java)

        setContent {
            TodoScreen(viewModel)
        }
    }
}
