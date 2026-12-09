package com.kadico.vk_project.app.di

import com.kadico.core.coroutines.CoroutineDispatchers
import com.kadico.core.coroutines.CoroutineDispatchersImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton




/**
 * Модуль Hilt, отвечающий за организацию внедрения
 * зависимости типа CoroutineDispatchers.
 *
 * Определяет привязку интерфейса CoroutineDispatchers
 * к его конкретной реализации CoroutineDispatchersImpl.
 */
@Module
@InstallIn(SingletonComponent::class)
interface DispatchersModule {


    /**
     * Сообщает Hilt, какую конкретную реализацию
     * необходимо предоставлять при запросе зависимости
     * типа CoroutineDispatchers.
     */
    @Binds
    @Singleton
    fun bindDispatchers(
        impl: CoroutineDispatchersImpl
    ): CoroutineDispatchers
}