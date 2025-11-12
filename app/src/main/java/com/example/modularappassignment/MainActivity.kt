package com.example.modularappassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.modularappassignment.ui.theme.ModularAppAssignmentTheme
import com.example.userdetails.UserDetailsScreen
import com.example.userlist.userlist.UserListScreen
import dagger.hilt.android.AndroidEntryPoint

const val USER_LIST_ROUTE = "userList"
const val USER_DETAIL_ROUTE = "userDetail/{userId}"

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModularAppMainView()
        }
    }
}

@Composable
fun ModularAppMainView() {
    ModularAppAssignmentTheme {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = USER_LIST_ROUTE) {

            // User list screen
            composable("userList") {
                UserListScreen { userId ->
                    navController.navigate("userDetail/$userId")
                }
            }

            // User details screen
            composable(
                route = USER_DETAIL_ROUTE
            ) { backStackEntry ->
                val userId = backStackEntry.arguments?.getString("userId")?.toIntOrNull() ?: 0
                UserDetailsScreen(
                    userId = userId,
                    onBackClicked = { navController.popBackStack() }
                )
            }
        }
    }
}