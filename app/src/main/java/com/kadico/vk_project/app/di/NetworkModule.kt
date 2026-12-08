package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.data.network.AppApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton


/**
 * DI-модуль, определяющий способ создания и предоставления зависимостей,
 * необходимых для сетевого взаимодействия
 */





@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {




    /**
     * Базовый URL сервера, к которому будем делать запросы
     */
    private const val BASE_URL =
            "http://185.103.109.134/"




    /**
     * Создаёт и предоставляет HTTP-клиент OkHttp,
     * отвечающий за отправку HTTP-запросов
     * и получение HTTP-ответов от сервера.
     */
    @Provides
    @Singleton
    fun provideOkHttp(): OkHttpClient {
        return OkHttpClient.Builder()
            .build()
    }




    /**
     * Создаёт и предоставляет экземпляр Retrofit,
     * предназначенный для создания реализаций API-интерфейсов
     * и организации сетевого взаимодействия через них
     */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(
                Json.asConverterFactory(
                    "application/json".toMediaType()
                )
            )
            .build()
    }





    /**
     * Создаёт и предоставляет API Service - реализацию API-интерфейса AppInfoApiService
     * с помощью Retrofit
     *
     * Полученная реализация позволяет выполнять сетевые операции,
     * объявленные в API-интерфейсе
     *
     * При вызове методов этого объекта Retrofit формирует соответствующие HTTP-запросы, а OkHttp обеспечивает их выполнение
     *
     * Для того, чтобы воспользоваться этим объектом, нужно создать класс, требующий внедрение зависимости типа API-интерфейса - RepositoryImpl
     */
    @Provides
    @Singleton
    fun provideAppInfo(
        retrofit: Retrofit
    ): AppApiService {
        return retrofit.create(AppApiService::class.java)
    }







}


