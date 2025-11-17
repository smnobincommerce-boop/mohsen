package com.example.leitnerbox.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.leitnerbox.presentation.ui.ImportExportScreen
import com.example.leitnerbox.presentation.ui.LessonListScreen
import com.example.leitnerbox.presentation.ui.MainScreen
import com.example.leitnerbox.presentation.ui.ReviewScreen
import com.example.leitnerbox.presentation.ui.SearchScreen
import com.example.leitnerbox.presentation.ui.SettingsScreen
import com.example.leitnerbox.presentation.ui.StatsScreen
import com.example.leitnerbox.presentation.viewmodel.ReviewViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                onNavigateToReview = { navController.navigate("review") },
                onNavigateToImportExport = { navController.navigate("import_export") },
                onNavigateToSettings = { navController.navigate("settings") },
                onNavigateToSearch = { navController.navigate("search") },
                onNavigateToStats = { navController.navigate("stats") },
                onNavigateToLessons = { navController.navigate("lessons") }
            )
        }
        composable("review") {
            val viewModel: ReviewViewModel = hiltViewModel()
            ReviewScreen(viewModel = viewModel)
        }
        composable(
            route = "review/{lessonTag}",
            arguments = listOf(navArgument("lessonTag") { type = NavType.StringType })
        ) { backStackEntry ->
            val viewModel: ReviewViewModel = hiltViewModel()
            ReviewScreen(viewModel = viewModel)
        }
        composable("settings") {
            SettingsScreen()
        }
        composable("import_export") {
            ImportExportScreen()
        }
        composable("search") {
            SearchScreen()
        }
        composable("stats") {
            StatsScreen()
        }
        composable("lessons") {
            LessonListScreen(onNavigateToReview = { lessonTag ->
                navController.navigate("review/$lessonTag")
            })
        }
    }
}
