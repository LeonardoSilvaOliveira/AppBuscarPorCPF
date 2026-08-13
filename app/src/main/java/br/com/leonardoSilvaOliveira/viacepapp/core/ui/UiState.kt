package br.com.leonardoSilvaOliveira.viacepapp.core.ui

sealed class UiState<out T> {

    data object Initial : UiState<Nothing>()

    data object Loading : UiState<Nothing>()

    data class Sucess<T>(
        val data: T
    ) : UiState<T>()

    data class Error(
        val message: String
    ) : UiState<Nothing>()
}