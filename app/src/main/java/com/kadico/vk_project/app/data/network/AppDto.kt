package com.kadico.vk_project.app.data.network

import kotlinx.serialization.Serializable










/**
 * Data Transfer Object (DTO) — модель данных, предназначенная
 * для передачи данных между приложением и внешним источником.
 *
 * Описывает структуру данных в соответствии
 * с контрактом API удалённого сервера.
 *
 * Используется при десериализации полученных от сервера данных.
 * Впоследствии преобразуется в доменную модель посредством Mapper.
 */
@Serializable
data class AppDto(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val iconUrl: String
)