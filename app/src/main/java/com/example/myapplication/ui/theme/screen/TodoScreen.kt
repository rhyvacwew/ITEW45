package com.example.myapplication.ui.theme.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.myapplication.viewmodel.TodoViewModel

@Composable
fun TodoScreen(viewModel: TodoViewModel) {

    val pagingItems = viewModel.todos.collectAsLazyPagingItems()

    LazyColumn {

        items(
            count = pagingItems.itemCount
        ) { index ->

            val todo = pagingItems[index]

            todo?.let {
                Text(
                    text = it.title,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        if (pagingItems.loadState.append is LoadState.Loading) {
            item {
                CircularProgressIndicator(
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
