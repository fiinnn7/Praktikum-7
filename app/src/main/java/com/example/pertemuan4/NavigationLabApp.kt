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
import com.example.pertemuan4.data.remote.RetrofitClient
import com.example.pertemuan4.data.remote.StudentRemoteDataSource
import com.example.pertemuan4.data.repository.DefaultStudentRepository
import com.example.pertemuan4.data.repository.StudentRepository
import com.example.pertemuan4.ui.detail.DetailViewModel
import com.example.pertemuan4.ui.home.HomeViewModel
import com.example.pertemuan4.ui.screens.AboutScreen
import com.example.pertemuan4.ui.screens.DetailScreen
import com.example.pertemuan4.ui.screens.HomeScreen
import com.example.pertemuan4.ui.screens.ProfileScreen

@Composable
fun NavigationLabApp() {
    val remoteDataSource = remember { StudentRemoteDataSource(RetrofitClient.apiService) }
    val repository: StudentRepository = remember {
        DefaultStudentRepository(remoteDataSource)
    }
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            val homeViewModel = remember { HomeViewModel(repository) }
            HomeScreen(
                uiState = homeViewModel.uiState,
                onStudentClick = { id -> navController.navigate(Routes.detail(id)) },
                onRetry = homeViewModel::retry,
                onSearch = homeViewModel::searchStudents,
                onSearchQueryChange = homeViewModel::updateSearchQuery,
                onOpenProfile = { navController.navigate(Routes.PROFILE) },
                onOpenAbout = { navController.navigate(Routes.ABOUT) }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("studentId") { type = NavType.IntType })
        ) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getInt("studentId") ?: 0
            val detailViewModel: DetailViewModel =
                viewModel(factory = DetailViewModel.factory(repository))
            LaunchedEffect(studentId) { detailViewModel.loadStudent(studentId) }
            DetailScreen(
                onBack = { navController.popBackStack() },
                uiState = detailViewModel.uiState
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.ABOUT) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}
