package com.kadico.vk_project.app.data

import com.kadico.vk_project.app.domain.AppInfo
import com.kadico.vk_project.app.domain.AppInfoRepository
import javax.inject.Inject


/**
 * RepositoryImpl обращается к конкретным источникам данным,
 * используя операции из интерфейса репозитория
 */






class AppInfoRepositoryImpl @Inject constructor(
    private val api: AppInfoApi,
    private val mapper: AppInfoMapper
): AppInfoRepository {


    override suspend fun getAppInfo(id: String): AppInfo {
        val dto = api.get()
        val domain = mapper.map(dto)

        return domain
    }


    override suspend fun getListApps(): List<AppInfo> {

        val dtoList = api.getListApps()

        val domainList = dtoList.map { dto ->
            mapper.map(dto)
        }

        return domainList
    }

}