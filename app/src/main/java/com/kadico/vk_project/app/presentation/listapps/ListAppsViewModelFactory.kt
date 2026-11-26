package com.kadico.vk_project.app.presentation.listapps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider











class ListAppsViewModelFactory @Inject constructor(                                                     // Фабрика по созданию экземпляров ViewModel
    private val provider: Provider<ListAppsViewModel>
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        require(modelClass == ListAppsViewModel::class.java)

        return modelClass.cast(provider.get())
            ?: error("Cannot create ViewModel")
    }
}