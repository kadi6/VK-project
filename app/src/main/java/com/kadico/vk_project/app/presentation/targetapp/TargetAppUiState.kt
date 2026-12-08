package com.kadico.vk_project.app.presentation.targetapp

import com.kadico.vk_project.app.domain.App


/**
 * Модель состояний экрана TargetApp, определяющееся результатом сетевой операции
 */

sealed interface TargetAppUiState {

    data object Loading: TargetAppUiState

    data class Success(
        val targetApp: App
    ): TargetAppUiState

    data object Error: TargetAppUiState

}