package com.example.myapplication.ui.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.ui.screen.AddTransactionScreen
import com.example.myapplication.ui.screen.AuthScreen
import com.example.myapplication.ui.screen.TransactionListScreen

sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object TransactionList : Screen("transaction_list")
    object AddTransaction : Screen("add_transaction/{transactionId}") {
        fun passArgs(transactionId: String = "new") = "add_transaction/$transactionId"
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    var isAuthenticated by remember { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = if (isAuthenticated) Screen.TransactionList.route else Screen.Auth.route
    ) {
        composable(Screen.Auth.route) {
            AuthScreen(
                onLoginSuccess = {
                    isAuthenticated = true
                    navController.navigate(Screen.TransactionList.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.TransactionList.route) {
            TransactionListScreen(
                onAddTransaction = {
                    navController.navigate(Screen.AddTransaction.passArgs("new"))
                },
                onEditTransaction = { transactionId ->
                    navController.navigate(Screen.AddTransaction.passArgs(transactionId))
                },
                onLogout = {
                    isAuthenticated = false
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Screen.AddTransaction.route,
            arguments = listOf(navArgument("transactionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val transactionId = backStackEntry.arguments?.getString("transactionId") ?: "new"
            AddTransactionScreen(
                transactionId = transactionId,
                onSave = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}