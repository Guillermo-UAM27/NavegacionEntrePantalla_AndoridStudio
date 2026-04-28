package ni.edu.uam.navegacionentrepantalla.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ni.edu.uam.navegacionentrepantalla.ui.screens.DetailScreen
import ni.edu.uam.navegacionentrepantalla.ui.screens.HomeScreen
import ni.edu.uam.navegacionentrepantalla.ui.screens.ProfileScreen
import ni.edu.uam.navegacionentrepantalla.ui.viewmodel.ProfilesViewModel

@Composable
fun AppNavHost(profilesViewModel: ProfilesViewModel) {
    val navController = rememberNavController()
    val navigateSingleTop: (String) -> Unit = { route ->
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onGoToDetail = { navigateSingleTop(Routes.DETAIL) },
                onGoToProfile = { navigateSingleTop(Routes.PROFILE) }
            )
        }
        composable(Routes.DETAIL) {
            DetailScreen(
                savedProfilesCount = profilesViewModel.profiles.size,
                initialNombre = "",
                initialDescripcion = "",
                initialFotoUri = "",
                isEditing = false,
                onSaveProfile = { nombre, descripcion, fotoUri ->
                    profilesViewModel.addProfile(nombre, descripcion, fotoUri)
                    navigateSingleTop(Routes.PROFILE)
                },
                onGoToHome = { navigateSingleTop(Routes.HOME) }
            )
        }
        composable(
            route = Routes.DETAIL_EDIT,
            arguments = listOf(navArgument("profileId") { type = NavType.LongType })
        ) { backStackEntry ->
            val profileId = backStackEntry.arguments?.getLong("profileId") ?: -1L
            val perfil = profilesViewModel.getProfile(profileId)
            DetailScreen(
                savedProfilesCount = profilesViewModel.profiles.size,
                initialNombre = perfil?.nombre.orEmpty(),
                initialDescripcion = perfil?.descripcion.orEmpty(),
                initialFotoUri = perfil?.fotoUri.orEmpty(),
                isEditing = perfil != null,
                onSaveProfile = { nombre, descripcion, fotoUri ->
                    if (perfil != null) {
                        profilesViewModel.updateProfile(profileId, nombre, descripcion, fotoUri)
                    } else {
                        profilesViewModel.addProfile(nombre, descripcion, fotoUri)
                    }
                    navigateSingleTop(Routes.PROFILE)
                },
                onGoToHome = { navigateSingleTop(Routes.HOME) }
            )
        }
        composable(Routes.PROFILE) {
            ProfileScreen(
                profiles = profilesViewModel.profiles,
                onGoToHome = { navigateSingleTop(Routes.HOME) },
                onGoToDetail = { navigateSingleTop(Routes.DETAIL) },
                onEditProfile = { profileId ->
                    navigateSingleTop(Routes.detailEdit(profileId))
                }
            )
        }
    }
}
