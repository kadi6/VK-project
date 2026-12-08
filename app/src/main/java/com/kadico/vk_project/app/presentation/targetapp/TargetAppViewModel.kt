package com.kadico.vk_project.app.presentation.targetapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kadico.vk_project.app.domain.GetAppUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException







/**
 * ViewModel экрана приложения
 */
@HiltViewModel
class TargetAppViewModel @Inject constructor(
    private val getAppUseCase: GetAppUseCase
): ViewModel() {



    /**
     * Изменяемый поток состояния, хранящий актуальное
     * состояние пользовательского интерфейса.
     * */
    private val _uiState =
        MutableStateFlow<TargetAppUiState>(
            TargetAppUiState.Loading
        )



    /**
     * Поток состояния, предоставляемый пользовательскому
     * интерфейсу для наблюдения за изменениями UI State.
     *
     * Не предоставляет возможности напрямую изменять состояние.
     */
    val uiState: StateFlow<TargetAppUiState> = _uiState.asStateFlow()





    /**
     * Запускает сценарий получения фотографий посредством Use Case
     * и обновляет состояние пользовательского интерфейса
     * в соответствии с ходом и результатом выполнения операции.
     */
    private fun loadTargetApp(id: String) {
        viewModelScope.launch {
            try {

                // Выполняем сценарий получения целевого приложения
                val result = getAppUseCase.getApp(id)

                // Обновляем UI State, передавая полученные данные
                _uiState.value =
                    TargetAppUiState.Success(result)

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                _uiState.value =
                    TargetAppUiState.Error
            }
        }
    }
}