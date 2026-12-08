package com.kadico.vk_project.app.domain

import javax.inject.Inject


/**
 * Операция получения данных одного приложения
 */


interface GetAppUseCase {
    suspend fun getApp(id: String) : App
}


class GetAppUseCaseImpl @Inject constructor(
    private val repository: AppRepository                                                        // В зависимость указываем интерфейс
) : GetAppUseCase {

    override suspend fun getApp(id: String) : App {
        val targetApp = repository.getApp(id)
        return targetApp
    }

}