package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.domain.GetAppInfoUseCase
import com.kadico.vk_project.app.domain.GetAppInfoUseCaseImpl
import com.kadico.vk_project.app.domain.GetListAppsUseCase
import com.kadico.vk_project.app.domain.GetListAppsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


/**
 * DI-модуль, определяющий соответствие между интерфейсами
 * UseCase и их конкретными реализациями
 */





@Module
@InstallIn(SingletonComponent::class)
interface UseCaseBinds {


    @Binds
    @Singleton
    fun bindUseCase(
        impl: GetAppInfoUseCaseImpl
    ): GetAppInfoUseCase


    @Binds
    @Singleton
    fun bindGetListAppsUseCase(
        impl: GetListAppsUseCaseImpl
    ): GetListAppsUseCase

}