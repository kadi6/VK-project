package com.kadico.vk_project.app.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.kadico.vk_project.R
import com.kadico.vk_project.app.presentation.listapps.ListApps
import com.kadico.vk_project.app.presentation.listapps.ListAppsViewModel


/*
    Создание и описание NavHost, регистрация экранов
*/





// Stateless composable
@Composable
fun AppNavHost(
    modifier: Modifier,
    navController: NavHostController,
    viewModel: ListAppsViewModel
) {

    val appNavigator = remember(navController) {
        AppNavigatorImpl(navController = navController)
    }



    NavHost(
        navController = navController,
        startDestination = ListAppsRoute,
        modifier = modifier
    ) {

        composable<ListAppsRoute> {
            ListApps(
                viewModel = viewModel,                                                                  //  Передаем ViewModel экрану
                onAppClick = { navController.navigate(DetailsRoute) }
            )
        }


        composable<DetailsRoute> {
            Text(stringResource(R.string.details_screen_temporarily_disabled))
        }
//        composable<DetailsRoute> {
//            AppDetailsScreen(
//                navigator = appNavigator
//            )
//        }

    }

}