package com.kadico.vk_project.app.presentation.listapps

import com.kadico.vk_project.app.domain.App





/**
 * Модель состояний экрана ListApps, определяющееся результатом сетевой операции
 */

sealed interface ListAppsUiState {

    data object Loading : ListAppsUiState

    data class Success(
        val apps: List<App>,
        val ratings: Map<String, Float> = emptyMap()
    ) : ListAppsUiState

    data object Error : ListAppsUiState
}