package com.example.pertemuan4

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pertemuan4.data.repository.DefaultStudentRepository
import com.example.pertemuan4.data.source.StudentLocalDataSource
import com.example.pertemuan4.ui.detail.DetailViewModel
import com.example.pertemuan4.ui.home.HomeViewModel
import com.example.pertemuan4.ui.screens.AboutScreen
import com.example.pertemuan4.ui.screens.DetailScreen
import com.example.pertemuan4.ui.screens.HomeScreen
import com.example.pertemuan4.ui.screens.ProfileScreen

@Composable
fun NavigationLabApp() {
    val dataSource = remember { StudentLocalDataSource() }
    val repository = remember { DefaultStudentRepository(dataSource) }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(repository)
            )

            LaunchedEffect(Unit) {
                homeViewModel.loadStudents()
            }

            HomeScreen(
                uiState = homeViewModel.uiState,
                onOpenDetail = { studentId ->
                    navController.navigate(Routes.detail(studentId))
                },
                onOpenProfile = {
                    navController.navigate(Routes.PROFILE)
                },
                onOpenAbout = {
                    navController.navigate(Routes.ABOUT)
                }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("studentId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val studentId =
                backStackEntry.arguments?.getInt("studentId") ?: -1

            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.factory(repository)
            )
            LaunchedEffect(studentId) {
                viewModel.loadStudent(studentId)
            }

            DetailScreen(
                studentId = studentId,
                uiState = viewModel.uiState,
                onBack = {
                    navController.popBackStack()
                },
                onOpenProfile = {
                    navController.navigate(Routes.PROFILE)
                }
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.ABOUT) {
            AboutScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}