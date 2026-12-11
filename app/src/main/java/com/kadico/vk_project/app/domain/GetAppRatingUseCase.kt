package com.kadico.vk_project.app.domain

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject



/**
 * Определяет сценарии получения рейтингов
 * для коллекции приложений.
 */
interface GetAppRatingUseCase {

    /**
     * Последовательное получение рейтингов приложений.
     */
    suspend fun getAppRatingSequentially(ids: List<String>): Map<String, Float>


    /**
     * Параллельное получение рейтингов приложений.
     */
    suspend fun getAppRatingConcurrency(ids: List<String>): Map<String, Float>
}






class GetAppRatingUseCaseImpl @Inject constructor(
    private val appRepository: AppRepository
) : GetAppRatingUseCase {




    override suspend fun getAppRatingSequentially(ids: List<String>): Map<String, Float> {


        /**
         * Здесь запрос рейтинга с сервера будет последовательно делаться для каждого элемента коллекции приложений
         */
        val ratings = ids.map { id ->
            id to appRepository.getAppRating(id)
        }.toMap()

        return ratings
    }



    /**
     * Конкурентно получает рейтинги приложений.
     *
     * Для каждого элемента коллекции (приложения) создаётся дочерняя корутина.
     */
    override suspend fun getAppRatingConcurrency(ids: List<String>): Map<String, Float> {

        return coroutineScope {

            val deferredRatings = ids.map { id ->
                async {
                    id to appRepository.getAppRating(id)
                }
            }

            val ratings = deferredRatings.awaitAll().toMap()

            ratings                                                                                     // Последнее выражение лямбды, является ее возвращаемым значением

        }
    }


}