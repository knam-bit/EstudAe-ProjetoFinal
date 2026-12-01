
package com.example.estudai.ui

sealed interface UiState<out T> {

    data object Carregando : UiState<Nothing>

    data object Vazio : UiState<Nothing>

    data class Erro(
        val mensagem: String
    ) : UiState<Nothing>

    data class Sucesso<T>(
        val itens: List<T>
    ) : UiState<T>
}
