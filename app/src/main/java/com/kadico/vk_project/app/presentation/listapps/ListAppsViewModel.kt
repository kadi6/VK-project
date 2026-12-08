package com.kadico.vk_project.app.presentation.listapps

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kadico.vk_project.app.domain.GetAppListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException










/**
 * ViewModel отвечает за управление состоянием
 * пользовательского интерфейса экрана фотографий Марса
 *
 * Использует Use Case для выполнения сценария получения фотографий и на основании результата его выполнения
 * формирует состояние пользовательского интерфейса (UI State).
 */
@HiltViewModel
class ListAppsViewModel @Inject constructor(                                                            // @Inject tells Dagger how to create instances of ListAppsViewModel
    private val getAppListUseCase: GetAppListUseCase
) : ViewModel() {



    /**
     * Изменяемый поток состояния, хранящий актуальное
     * состояние пользовательского интерфейса.
     * */
    private val _uiState =
        MutableStateFlow<ListAppsUiState>(
            ListAppsUiState.Loading
        )



    /**
     * Поток состояния, предоставляемый пользовательскому
     * интерфейсу для наблюдения за изменениями UI State.
     *
     * Не предоставляет возможности напрямую изменять состояние.
     */
    val uiState: StateFlow<ListAppsUiState> = _uiState.asStateFlow()





    /**
     * Инициирует получение фотографий
     * при создании экземпляра ViewModel.
     */
    init {
        loadAppList()
    }




    /**
     * Запускает сценарий получения фотографий посредством Use Case
     * и обновляет состояние пользовательского интерфейса
     * в соответствии с ходом и результатом выполнения операции.
     */
    private fun loadAppList() {
        viewModelScope.launch {
            try {

                // Выполняем сценарий получения списка приложений
                val result = getAppListUseCase.getAppList()

                // Обновляем UI State, передавая полученные данные
                _uiState.value =
                    ListAppsUiState.Success(result)

            } catch (e: CancellationException) {
                Log.e("AppListError", "Ошибка получения данных", e)
                if (e is HttpException) {
                    Log.e(
                        "AppListError",
                        "Request URL: ${e.response()?.raw()?.request?.url}"
                    )
                }
                throw e
            } catch (e: Exception) {
                Log.e("AppListError", "Ошибка получения данных", e)
                if (e is HttpException) {
                    Log.e(
                        "AppListError",
                        "Request URL: ${e.response()?.raw()?.request?.url}"
                    )
                }
                _uiState.value =
                    ListAppsUiState.Error
            }
        }
    }




}