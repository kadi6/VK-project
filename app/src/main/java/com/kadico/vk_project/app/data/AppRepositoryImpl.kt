package com.kadico.vk_project.app.data

import com.kadico.core.coroutines.CoroutineDispatchers
import com.kadico.vk_project.app.data.network.AppApiService
import com.kadico.vk_project.app.data.network.AppDto
import com.kadico.vk_project.app.data.network.AppListMapper
import com.kadico.vk_project.app.domain.App
import com.kadico.vk_project.app.domain.AppRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject


/**
 * RepositoryImpl обращается к конкретным источникам данным,
 * используя операции из интерфейса репозитория
 */






class AppRepositoryImpl @Inject constructor(
    private val apiService: AppApiService,
    private val mapper: AppListMapper,
    private val dispatchers: CoroutineDispatchers
): AppRepository {




    /**
     * Переопределяет метод интерфейса репозитория, предоставляя конкретную реализацию получения данных
     */
    override suspend fun getAppList( ): List<App> {


        /**
         * Инициирует сетевой запрос, используя объект API Service
         *
         * Получает список объектов от сервера в формате DTO
         */
        val dtoList: List<AppDto> = withContext(dispatchers.io()) {
            apiService.getAppListApi()
        }


        /**
         * Форматирует список объектов DTO в формат данных доменной модели
         */
        val domainList: List<App> = withContext(dispatchers.default()) {
            dtoList.map { dto ->
                mapper.map(dto)
            }
        }
        return domainList
    }





    override suspend fun getApp(id: String): App {


        val dto = withContext(dispatchers.io()) {
            apiService.getAppApi(id)
        }


        val domainModel = withContext(dispatchers.default()) {
            mapper.map(dto)
        }
        return domainModel
    }




    /**
     * Получает рейтинг конкретного приложения
     * по его идентификатору, обращаясь к источнику данных.
     */
    override suspend fun getAppRating(id: String): Float {

        val rating = withContext(dispatchers.io()) {
            apiService.getRating(id)
        }

        return rating
    }

}