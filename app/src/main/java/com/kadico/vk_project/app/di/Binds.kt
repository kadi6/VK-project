package com.kadico.vk_project.app.di

import com.kadico.vk_project.app.data.AppInfoRepositoryImpl
import com.kadico.vk_project.app.domain.AppInfoRepository
import com.kadico.vk_project.app.domain.GetAppInfoUseCase
import com.kadico.vk_project.app.domain.GetAppInfoUseCaseImpl
import dagger.Binds
import dagger.Module












@Module
interface RepositoryBinds {

    @Binds                                                                                              // Аннотация сообщает Dagger, что запрос зависимости типа AppInfoRepository должен удовлетворяться через привязку AppInfoRepositoryImpl
    fun bindRepository(
        impl: AppInfoRepositoryImpl
    ) : AppInfoRepository

}

@Module
interface UseCaseBinds {

    @Binds
    fun bindUseCase(
        impl: GetAppInfoUseCaseImpl
    ): GetAppInfoUseCase

}