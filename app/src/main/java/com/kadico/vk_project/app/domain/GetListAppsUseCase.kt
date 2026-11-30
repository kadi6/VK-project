package com.kadico.vk_project.app.domain

import javax.inject.Inject

/**
 * Операция получения списка приложений
 */




interface GetListAppsUseCase {
    suspend fun getListApps() : List<AppInfo>
}


class GetListAppsUseCaseImpl @Inject constructor(
    private val repository: AppInfoRepository                                                        // В зависимость указываем интерфейс
) : GetListAppsUseCase {

    override suspend fun getListApps() : List<AppInfo> {
        val listApps = repository.getListApps()
        return listApps
    }

}