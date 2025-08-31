package com.devanand.smartdailyexpensetracker

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.devanand.smartdailyexpensetracker.ui.viewmodel.ExpenseEntryViewModel
import com.devanand.smartdailyexpensetracker.ui.screens.ExpenseEntryScreen
import com.devanand.smartdailyexpensetracker.ui.screens.ExpenseListScreen
import com.devanand.smartdailyexpensetracker.ui.screens.ExpenseReportScreen
import com.devanand.smartdailyexpensetracker.ui.viewmodel.ExpenseListViewModel
import com.devanand.smartdailyexpensetracker.ui.viewmodel.ExpenseReportViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpenseApp()
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ExpenseApp(
    entryViewModel: ExpenseEntryViewModel = hiltViewModel(),
    listViewModel: ExpenseListViewModel = hiltViewModel(),
    reportViewModel: ExpenseReportViewModel = hiltViewModel()
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentDestination =
                    navController.currentBackStackEntryAsState().value?.destination
                val items = listOf(
                    Screen.Entry,
                    Screen.List,
                    Screen.Report
                )
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            when (screen) {
                                Screen.Entry -> Icon(Icons.Default.Add, contentDescription = null)
                                Screen.List -> Icon(Icons.Default.List, contentDescription = null)
                                Screen.Report -> Icon(Icons.Default.Star, contentDescription = null)
                            }
                        },
                        label = { Text(screen.title) },
                        selected = currentDestination?.route == screen.route,
                        onClick = {
                            if (currentDestination?.route != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Entry.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Entry.route) {
                ExpenseEntryScreen(navController = navController, viewModel = entryViewModel)
            }
            composable(Screen.List.route) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    ExpenseListScreen(viewModel = listViewModel)
                }
            }
            composable(Screen.Report.route) {
                ExpenseReportScreen(viewModel = reportViewModel)
            }
        }
    }
}

sealed class Screen(val route: String, val title: String) {
    object Entry : Screen("entry", "Add")
    object List : Screen("list", "Expenses")
    object Report : Screen("report", "Reports")
}

