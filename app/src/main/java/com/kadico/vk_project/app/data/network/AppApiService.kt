package com.kadico.vk_project.app.data.network

import retrofit2.http.GET
import retrofit2.http.Path


/**
 * API-интерфейс Retrofit, определяющий контракт
 * взаимодействия с удалённым источником данных.
 *
 * Реализация интерфейса создаётся Retrofit.
 */
interface AppApiService {



    /**
     * Получение списка всех приложений.
     */
    @GET("catalog")
    suspend fun getAppListApi(): List<AppDto>


    /**
     * Получение конкретного приложения по его идентификатору.
     */
    @GET("catalog/{id}")
    suspend fun getAppApi(
        @Path("id") id: String                                                                          // id: String — значение, которое будет подставлено в путь при вызове функции
    ): AppDto
}