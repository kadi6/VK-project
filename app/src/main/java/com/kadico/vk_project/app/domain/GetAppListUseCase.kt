package com.kadico.vk_project.app.domain

import javax.inject.Inject





/**
 * Операция получения данных списка приложений
 */




/**
 *     Use Case - зависит не от конкретной реализации репозитория, а от абстракции репозитория
 *     т.e в параметре конструктора Use Case указана зависимость (необходимая для его инициализации)
 *     не от конкретного типа, а от абстрактного интерфейса !!!
*/


/**
 * Use Case инкапсулируюет логику выполнения бизнес операции с данными
 *
 * - Отделяет логику выполнения сценария приложения
 * от логики получения данных.
 *
 * - Получение данных делегирует репозиторию,
 * взаимодействуя с ним через его интерфейс.
 */
interface GetAppListUseCase {
    suspend fun getAppList() : List<App>
}


class GetAppListUseCaseImpl @Inject constructor(
    private val repository: AppRepository                                                        // В зависимость указываем интерфейс
) : GetAppListUseCase {

    override suspend fun getAppList() : List<App> {
        val appList = repository.getAppList( )

        return appList

    }

}