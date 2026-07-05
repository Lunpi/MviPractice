package com.example.mvipractice

import androidx.compose.ui.graphics.vector.ImageVector

data class Destination(
    val route: String,
    val icon: ImageVector,
    val label: String,
)

sealed class Route(
    val route: String,
) {
    data object Counter : Route("counter")
    data object InfiniteList : Route("infiniteList")
}