package com.kadico.details.presentation.appdetails


import androidx.compose.runtime.Immutable
import com.kadico.details.domain.AppDetails
import com.kadico.details.domain.SimilarApp


// Модель состояний для кнопки
sealed interface InstallState {
    data object NotInstalled : InstallState
    data class Installing(val progress: Int) : InstallState // 0..100
    data object Installed : InstallState
}



// Модель состояний экрана
@Immutable
sealed interface AppDetailsState {
    data object Error : AppDetailsState
    data object Loading : AppDetailsState
    data class Content(
        val appDetails: AppDetails,
        val similarApps: List<SimilarApp>,
        val descriptionCollapsed: Boolean,
        val installState: InstallState                                                                  // Включаем состояние кнопки в общую модель состояний экрана, так как оно является его частью
    ) : AppDetailsState
}