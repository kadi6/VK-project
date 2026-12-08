package com.kadico.vk_project.app.data.network

import com.kadico.vk_project.app.domain.App
import javax.inject.Inject


/**
 * Mapper — класс, отвечающий за преобразование модели данных
 * внешнего источника (DTO) в доменную модель (Domain Model).

 * Позволяет сохранить независимость доменного слоя
 * от структуры данных внешних источников.
 */
class AppListMapper @Inject constructor() {


    /**
     * Преобразует объект AppInfoDto в объект AppInfo,
     * сопоставляя свойства исходной и доменной моделей.
     */
    fun map(dto: AppDto): App {
        return App(
            id = dto.id,
            iconUrl = dto.iconUrl,
            titleApp = dto.name,
            descriptionApp = dto.description,
            categoryApp = dto.category
        )
    }
}