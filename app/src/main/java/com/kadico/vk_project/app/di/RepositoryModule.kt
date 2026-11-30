package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.data.AppInfoRepositoryImpl
import com.kadico.vk_project.app.domain.AppInfoRepository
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

    @Binds                                                                                              // Аннотация сообщает Dagger, что запрос зависимости типа AppInfoRepository должен удовлетворяться через привязку AppInfoRepositoryImpl
    @Singleton
    fun bindRepository(
        impl: AppInfoRepositoryImpl
    ) : AppInfoRepository

}