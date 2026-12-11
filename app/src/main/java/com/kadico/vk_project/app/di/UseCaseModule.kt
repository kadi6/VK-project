package com.kadico.vk_project.app.di


import com.kadico.vk_project.app.domain.GetAppListUseCase
import com.kadico.vk_project.app.domain.GetAppListUseCaseImpl
import com.kadico.vk_project.app.domain.GetAppRatingUseCase
import com.kadico.vk_project.app.domain.GetAppRatingUseCaseImpl
import com.kadico.vk_project.app.domain.GetAppUseCase
import com.kadico.vk_project.app.domain.GetAppUseCaseImpl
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
    fun bindGetAppListUseCase(
        impl: GetAppListUseCaseImpl
    ): GetAppListUseCase


    @Binds
    @Singleton
    fun bindGetAppUseCase(
        impl: GetAppUseCaseImpl
    ): GetAppUseCase

    @Binds
    @Singleton
    fun bindGetAppRatingUseCase(
        impl: GetAppRatingUseCaseImpl
    ): GetAppRatingUseCase

}