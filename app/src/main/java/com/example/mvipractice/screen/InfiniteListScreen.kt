package com.example.mvipractice.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import com.example.mvipractice.intent.ListIntent
import com.example.mvipractice.model.ListItem
import com.example.mvipractice.repository.InfiniteListRepository
import com.example.mvipractice.viewmodel.InfiniteListViewModel

@Composable
fun InfiniteListScreen(
    modifier: Modifier = Modifier,
    viewModel: InfiniteListViewModel = viewModel(
        factory = InfiniteListViewModel.Factory(InfiniteListRepository())
    )
) {
    val state by viewModel.state.collectAsState()
    val listState = rememberLazyListState()
    val shouldLoadMore = remember {
        derivedStateOf {
            val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull() ?: return@derivedStateOf false
            lastVisibleItem.index > state.items.size - 5
        }
    }

    LaunchedEffect(Unit) {
        viewModel.onIntent(ListIntent.LoadInitial)
    }

    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value && !state.isLoading) {
            viewModel.onIntent(ListIntent.LoadMore)
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = listState,
        ) {
            if (state.items.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            items(state.items.size) { index ->
                val item = state.items[index]
                ListItemCard(
                    listItem = item,
                    isSelected = state.selectedIds.contains(item.id),
                    onClick = {
                        viewModel.onIntent(ListIntent.Select(item.id))
                    },
                )
            }

            if (state.isLoading && state.items.isNotEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }

        if (state.selectedIds.isNotEmpty()) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "remove",
                modifier = Modifier
                    .padding(8.dp)
                    .align(Alignment.TopEnd)
                    .clickable {
                        viewModel.onIntent(ListIntent.Remove)
                    },
            )
        }
    }
}

@Composable
fun ListItemCard(
    listItem: ListItem,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Box {
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "selected",
                tint = Color.Blue,
                modifier = Modifier.align(Alignment.TopEnd),
            )
        }
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = listItem.thumbnail,
                    contentDescription = listItem.content,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .border(width = 1.dp, color = Color.LightGray, shape = CircleShape)
                        .background(Color.LightGray)
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                        .clickable { onClick() },
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(text = listItem.title, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = listItem.content, style = MaterialTheme.typography.bodyMedium)
                }
            }
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 8.dp),
                thickness = DividerDefaults.Thickness,
                color = DividerDefaults.color
            )
        }
    }
}