package com.example.smartqr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartqr.ui.screens.GeneratorScreen
import com.example.smartqr.ui.screens.ScannerScreen
import com.example.smartqr.ui.theme.SmartQRTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartQRTheme {
                val navController = rememberNavController()
                var currentRoute by remember { mutableStateOf("scanner") }

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                icon = { Icon(Icons.Default.Search, contentDescription = "Scan") },
                                label = { Text("Scanner") },
                                selected = currentRoute == "scanner",
                                onClick = {
                                    currentRoute = "scanner"
                                    navController.navigate("scanner")
                                }
                            )
                            NavigationBarItem(
                                icon = { Icon(Icons.Default.Add, contentDescription = "Create") },
                                label = { Text("Generate") },
                                selected = currentRoute == "generator",
                                onClick = {
                                    currentRoute = "generator"
                                    navController.navigate("generator")
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "scanner",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("scanner") { ScannerScreen() }
                        composable("generator") { GeneratorScreen() }
                    }
                }
            }
        }
    }
}