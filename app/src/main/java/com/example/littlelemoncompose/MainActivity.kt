package com.example.littlelemoncompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            MyBottomNavigation(navController = navController)
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier.padding(paddingValues)
        ) {
            NavHost(
                navController = navController,
                startDestination = Home.route
            ) {
                composable(Home.route) {
                    HomeScreen()
                }

                composable(Settings.route) {
                    SettingsScreen()
                }
            }
        }
    }
}

@Composable
fun MyBottomNavigation(navController: NavController) {

    val destinationList = listOf(
        Home,
        Settings
    )

    val selectedIndex = rememberSaveable {
        mutableStateOf(0)
    }

    NavigationBar {

        destinationList.forEachIndexed { index, destination ->

            NavigationBarItem(
                selected = index == selectedIndex.value,

                icon = {
                    if (destination == Home) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    }
                },

                label = {
                    Text(destination.route)
                },

                onClick = {
                    selectedIndex.value = index

                    navController.navigate(destination.route) {
                        popUpTo(Home.route)
                    }
                }
            )
        }
    }
}