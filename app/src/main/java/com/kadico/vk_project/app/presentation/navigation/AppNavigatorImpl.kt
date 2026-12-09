package com.kadico.vk_project.app.presentation.navigation

import androidx.navigation.NavController
import com.kadico.core.navigation.AppNavigator




    /*
        Interface Implementation
    */



class AppNavigatorImpl(
    private val navController: NavController
) : AppNavigator {
    override fun navigateToApps() {
        navController.navigate(ListAppsRoute)
    }
}