package com.example.uts_mp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.uts_mp2.ui.theme.UTS_MP2Theme

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Form : Screen("form")
    object Result : Screen("result/{nama}/{usia}/{jk}") {
        fun createRoute(nama: String, usia: String, jk: String) = "result/$nama/$usia/$jk"
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UTS_MP2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(onNavigateToForm = { navController.navigate(Screen.Form.route) })
        }

        composable(Screen.Form.route) {
            FormScreen(
                onNavigateToResult = { nama, usia, jk ->
                    navController.navigate(Screen.Result.createRoute(nama, usia, jk))
                }
            )
        }

        composable(Screen.Result.route) { backStackEntry ->
            val args = backStackEntry.arguments
            ResultScreen(
                nama = args?.getString("nama") ?: "N/A",
                usia = args?.getString("usia") ?: "N/A",
                jk = args?.getString("jk") ?: "N/A",
                onBackToHome = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
    }
}