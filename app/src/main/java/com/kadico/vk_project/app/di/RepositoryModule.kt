package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.data.AppRepositoryImpl
import com.kadico.vk_project.app.domain.AppRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


/**
 * DI-модуль, определяющий соответствие между интерфейсами
 * репозиториев и их конкретными реализациями
 */

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryBinds {




    /**
     * Связывает интерфейс AppInfoRepository
     * с его конкретной реализацией AppInfoRepositoryImpl.
     *
     * При запросе зависимости типа AppInfoRepository
     * Hilt предоставляет экземпляр AppInfoRepositoryImpl.
     */
    @Binds                                                                                              // Аннотация сообщает Dagger, что запрос зависимости типа AppInfoRepository должен удовлетворяться через привязку AppInfoRepositoryImpl
    @Singleton
    fun bindRepository(
        impl: AppRepositoryImpl
    ) : AppRepository

}