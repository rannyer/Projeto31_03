package com.example.projeto31_03.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projeto31_03.data.AuthReposiory
import com.example.projeto31_03.data.DataStoreManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel(application: Application): AndroidViewModel(application) {

    private val authRepository = AuthReposiory()
    private val dataStoreManager = DataStoreManager(application)

    private var _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState = _uiState

    val token = dataStoreManager.getToken().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading

            val result = authRepository.login(username, password)

            result.onSuccess { token ->
                dataStoreManager.saveToken(token)
                _uiState.value = LoginUiState.Success
            }.onFailure { exception ->
                _uiState.value = LoginUiState.Error(
                    exception.message ?: "Erro desconhecido"
                )
            }
        }
    }

    fun logout() {
        TODO("Not yet implemented")
    }


}