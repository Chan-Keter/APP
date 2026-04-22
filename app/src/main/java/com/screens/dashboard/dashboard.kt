package com.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

import com.google.firebase.auth.FirebaseAuth
import com.navigation.ROUTE_ADDPRODUCT
import com.navigation.ROUTE_LISTPRODUCTS
import com.navigation.ROUTE_LOGIN
import com.navigation.ROUTE_MYINTENTS
import com.screens.Homnescreen.HomeCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController) {

    val user = FirebaseAuth.getInstance().currentUser
    val username = user?.email ?: "User"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Welcome to my app", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.DarkGray
                ),
                actions = {

                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Person, contentDescription = "Contact", tint = Color.White)
                    }

                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                    }

                    TextButton(onClick = {
                        FirebaseAuth.getInstance().signOut()
                        navController.navigate(ROUTE_LOGIN) {
                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = true
                            }
                        }
                    }) {
                        Text("Logout", color = Color.White)
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar {

                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("HOME") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    label = { Text("SETTINGS") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("CONTACTS") }
                )
            }
        },

        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "add")
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(text = "Welcome $username")

            Spacer(modifier = Modifier.height(16.dp))

            HomeCard(
                title = "ADD Product",
                background = Color.Green,
                onclick = { navController.navigate(ROUTE_ADDPRODUCT) }
            )

            HomeCard(
                title = "Update Product",
                background = Color.Gray,
                onclick = { }
            )

            HomeCard(
                title = "Product List",
                background = Color.LightGray,
                onclick = { }
            )

            HomeCard(
                title = "My Intents",
                background = Color.Red,
                onclick = { navController.navigate(ROUTE_MYINTENTS) }
            )
            HomeCard(
                title = "My Intents",
                background = Color.Red,
                onclick = { navController.navigate(ROUTE_LISTPRODUCTS) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    DashboardScreen(navController = rememberNavController())
}