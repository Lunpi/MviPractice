package com.example.mvipractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mvipractice.screen.CounterScreen
import com.example.mvipractice.screen.InfiniteListScreen
import com.example.mvipractice.ui.theme.MviPracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val destinations = listOf(
                Destination(
                    route = Route.Counter.route,
                    icon = Icons.Default.Home,
                    label = "Counter",
                ),
                Destination(
                    route = Route.InfiniteList.route,
                    icon = Icons.AutoMirrored.Filled.List,
                    label = "InfiniteList",
                ),
            )
            MviPracticeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar(
                            windowInsets = NavigationBarDefaults.windowInsets
                        ) {
                            destinations.forEach {
                                NavigationBarItem(
                                    selected = it.route == navController.currentDestination?.route,
                                    onClick = {
                                        navController.navigate(it.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = it.icon,
                                            contentDescription = it.label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = it.label,
                                        )
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Route.Counter.route,
                        modifier = Modifier.padding(innerPadding),
                    ) {
                        composable(Route.Counter.route) {
                            CounterScreen()
                        }
                        composable(Route.InfiniteList.route) {
                            InfiniteListScreen()
                        }
                    }
                }
            }
        }
    }
}