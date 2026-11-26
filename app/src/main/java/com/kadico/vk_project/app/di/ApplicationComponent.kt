package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.presentation.MainActivity
import com.kadico.vk_project.app.presentation.listapps.ListAppsViewModelFactory
import dagger.Component








    /*
        Root composition    ---
    */







@Component(
    modules = [
        RepositoryBinds::class,                                                                          // Подключаем к компоненту привязку конкретной реализации к интерфейсу репозитория,
                                                                                                        // чтобы Dagger знал какую зависимость использовать при создании экземпляра UseCase

        UseCaseBinds::class
    ]
)
interface ApplicationComponent {



    // Provision methods

    fun viewModelFactory(): ListAppsViewModelFactory                                                    // Получение экземпляра Фабрики ViewModel






    // Requests for injection

    fun inject(activity: MainActivity) : Unit                                                           // Внедрение зависимости в объект, который уже существует


}