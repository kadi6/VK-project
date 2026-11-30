package com.kadico.vk_project.app.presentation.listapps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kadico.vk_project.app.domain.GetListAppsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException


@HiltViewModel
class ListAppsViewModel @Inject constructor(                                                            // @Inject tells Dagger how to create instances of ListAppsViewModel
    private val getListAppsUseCase: GetListAppsUseCase
) : ViewModel() {


    private val _uiState =
        MutableStateFlow<ListAppsUiState>(
            ListAppsUiState.Loading
        )


    val uiState = _uiState.asStateFlow()


    init {
        loadAppInfo()
    }


    private fun loadAppInfo() {
        viewModelScope.launch {
            try {
                val result = getListAppsUseCase.getListApps()

                _uiState.value =
                    ListAppsUiState.Success(result)

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value =
                    ListAppsUiState.Error
            }
        }
    }
}