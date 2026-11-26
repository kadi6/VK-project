package com.kadico.vk_project.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.kadico.vk_project.app.App
import com.kadico.vk_project.app.presentation.listapps.ListAppsViewModel
import com.kadico.vk_project.app.presentation.navigation.AppNavHost
import com.kadico.vk_project.app.presentation.theme.VKprojectTheme








    /*
        MainActivity    ---     Точка входа в пользовательский интерфейс приложения
    */









class MainActivity : ComponentActivity() {



    private lateinit var listAppsViewModel: ListAppsViewModel



    override fun onCreate(savedInstanceState: Bundle?) {


        val app = application as App
        val applicationComponent = app.applicationComponent                                             // Получаем экземпляр контейнера зависимостей


        val viewModelProviderFactory = applicationComponent.viewModelFactory()                          // Получаем экземпляр фабрики из контейнера зависимостей
        val viewModelProvider = ViewModelProvider(this, viewModelProviderFactory)                // Создаём ViewModelProvider с нашей фабрикой
        listAppsViewModel = viewModelProvider[ListAppsViewModel::class.java]                            // Получаем нужную ViewModel



        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VKprojectTheme {


                val navController = rememberNavController()                                             // State Holder для NavHost


                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->

                    AppNavHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController,
                        viewModel = listAppsViewModel
                    )

                }
            }
        }
    }


}