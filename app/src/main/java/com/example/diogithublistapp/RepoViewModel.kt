package com.example.diogithublistapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.diogithublistapp.data.RepoDTO
import com.example.diogithublistapp.data.GitHubService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Representa os estados possíveis da tela
sealed class UIState {
    object Idle : UIState()
    object Loading : UIState()
    data class Success(val list: List<RepoDTO>) : UIState()
    data class Error(val message: String) : UIState()
}

@HiltViewModel
class RepoViewModel @Inject constructor(
    private val service: GitHubService // Injetado pelo Hilt
) : ViewModel() {

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState = _uiState.asStateFlow()

    fun searchRepos(user: String) {
        if (user.isBlank()) return

        viewModelScope.launch {
            _uiState.value = UIState.Loading
            try {
                val response = service.getUserRepos(user)
                _uiState.value = UIState.Success(response)
            } catch (e: Exception) {
                _uiState.value = UIState.Error("Usuário não encontrado ou erro de conexão")
            }
        }
    }
}