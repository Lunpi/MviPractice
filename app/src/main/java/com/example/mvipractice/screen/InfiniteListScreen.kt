package com.example.mvipractice.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.mvipractice.api.ListMockApi
import com.example.mvipractice.model.ListItem
import com.example.mvipractice.repository.InfiniteListRepository
import com.example.mvipractice.viewmodel.InfiniteListViewModel

@Composable
fun InfiniteListScreen(
    modifier: Modifier = Modifier,
    viewModel: InfiniteListViewModel = viewModel(
        factory = InfiniteListViewModel.Factory(InfiniteListRepository(ListMockApi()))
    )
) {
    val listItems = viewModel.itemFlow.collectAsLazyPagingItems()
    val isRefreshing = listItems.loadState.refresh is LoadState.Loading

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            if (isRefreshing) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            items(listItems.itemCount) { index ->
                val listItem = listItems[index]
                if (listItem != null) {
                    ListItemCard(listItem)
                }
            }

            when (listItems.loadState.append) {
                is LoadState.Loading -> {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is LoadState.Error -> {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("Error: ${(listItems.loadState.append as LoadState.Error).error}")
                        }
                    }
                }

                else -> {}
            }
        }
    }
}

@Composable
fun ListItemCard(
    listItem: ListItem
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(modifier = Modifier.padding(horizontal = 12.dp), text = listItem.title)
        Spacer(modifier = Modifier.height(8.dp))
        Text(modifier = Modifier.padding(horizontal = 12.dp), text = listItem.content)
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
    }
}