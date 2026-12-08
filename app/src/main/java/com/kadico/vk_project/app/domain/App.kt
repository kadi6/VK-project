package com.kadico.vk_project.app.domain









/**
 * Модель данных приложения
 *
 * Domain model - модель предметной области нашего приложения
 */
data class App(
    val id: String,
    val iconUrl: String,
    val titleApp: String,
    val descriptionApp: String,
    val categoryApp: String
)