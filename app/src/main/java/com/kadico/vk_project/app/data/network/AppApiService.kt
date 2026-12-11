package com.kadico.vk_project.app.data.network

import kotlinx.coroutines.delay
import retrofit2.http.GET
import retrofit2.http.Path


/**
 * API-интерфейс Retrofit, определяющий контракт
 * взаимодействия с удалённым источником данных.
 * - Определяет какие операции доступны клиенту
 * - Реализация интерфейса создаётся Retrofit.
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
    suspend fun getAppApi(@Path("id") id: String): AppDto                                               // id: String — значение, которое будет подставлено в путь при вызове функции




    /**
     * Получение рейтинга конкретного приложения
     */
    // GET("catalog/{id}/rating")
    suspend fun getRating(id: String): Float {
        delay(50)
        return (30..50).random() / 10f
    }


}