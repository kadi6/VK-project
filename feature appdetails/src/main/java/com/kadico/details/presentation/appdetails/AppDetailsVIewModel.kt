package com.kadico.details.presentation.appdetails


import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kadico.details.domain.GetAppDetailsUseCase
import com.kadico.details.domain.GetSimilarAppsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val getSimilarAppsUseCase: GetSimilarAppsUseCase,
) : ViewModel() {


    // Создаем объект потока, который хранит актуальный экземпляр модели состояния экрана
    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()


    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()




    // Свойства для управления корутинами
    private var loadingJob: Job? = null
    private var installJob: Job? = null

    init {
        getAppDetails()
    }

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppDetailsEvent.UnderDevelopment)
        }
    }

    fun collapseDescription() {
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(descriptionCollapsed = true)
            } else {
                currentState
            }
        }
    }



    // Операция в ответ на действие пользователя
    fun onInstallClick() {


        /**
         * Логика обработки нажатия кнопки
         *
         * - Нужно изменить состояние потока для кнопки
         * - Нужно запустить операцию загрузки
         * - При повторном нажатии отменить операцию
         */


        // Прежде чем выполнить какое-либо действие, нам необходимо получить и проанализировать актуальное состояние кнопки
        val current = _state.value
        if (current !is AppDetailsState.Content) return

        // Исходя из состояния Installing делаем действия при нажатии кнопки
        if (current.installState is InstallState.Installing) {
            installJob?.cancel()

            // Возвращаем кнопку в начальное состояние, при отмене корутины
            _state.update { currentState ->
                if (currentState is AppDetailsState.Content) {
                    currentState.copy(                                                                  // Не изменяем существующий экземпляр состояния, а заменяем его новым экземпляром, отражающим актуальное состояние кнопки
                        installState = InstallState.NotInstalled
                    )
                } else {
                    currentState
                }
            }

        } else {
            installJob = viewModelScope.launch {
                emulateInstall()
            }
        }



    }


    // Операция установки
    private suspend fun emulateInstall() {


        /**
         * Последовательно формируем новые экземпляры состояния экрана
         *
         * - В процессе выполнения операции последовательно
         * - формируем новые экземпляры состояния экрана,
         * - изменяя состояние кнопки в зависимости от прогресса.
         */

        for (progress in 0..100 step 5) {

            if (progress != 0) {
                delay(150)
            }

            _state.update { currentState ->
                if (currentState is AppDetailsState.Content) {
                    currentState.copy(
                        installState = InstallState.Installing(progress)
                    )
                } else {
                    currentState
                }
            }


        }


        // После успешного завершения цикла формируем конечное состояние установки — Installed
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(
                    installState = InstallState.Installed
                )
            } else {
                currentState
            }
        }

    }









    // Формируем состояния потока на основе получения данных или действия пользователя
    fun getAppDetails() {
        loadingJob?.cancel()
        loadingJob = viewModelScope.launch {
            _state.value = AppDetailsState.Loading

            try {
                val similarApps = getSimilarAppsUseCase()

                // Собираем поток состояний данных и обновляем поток состояний UI реактивно
                getAppDetailsUseCase("fa2e31b8-1234-4cf7-9914-108a170a1b01").collect { appDetails ->
                    val currentState = _state.value
                    _state.value = AppDetailsState.Content(
                        appDetails = appDetails,
                        similarApps = similarApps,
                        descriptionCollapsed = (currentState as? AppDetailsState.Content)
                            ?.descriptionCollapsed ?: false,


                        /**
                         * - Инициализация состояния кнопки — при первоначальном формировании Content.
                         * - Сохранение состояния кнопки — при повторном формировании Content вследствие поступления новых доменных данных.
                         */
                        installState = (currentState as? AppDetailsState.Content)                       // Приводим AppDetailsState к AppDetailsState.Content, для того
                            ?.installState ?: InstallState.NotInstalled                                 // чтобы обратиться к свойству installState и задать для кнопки состояние
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = AppDetailsState.Error
                Log.e("AppDetailsViewModel", "Failed to load app details", e)
            }
        }
    }
}
