
package com.example.estudai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estudai.data.Tarefa
import com.example.estudai.data.TarefaDao
import com.example.estudai.ui.UiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TarefaViewModel(
    private val dao: TarefaDao
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<Tarefa>>(UiState.Carregando)

    val uiState: StateFlow<UiState<Tarefa>> = _uiState

    private var carregarJob: Job? = null

    init {
        carregarTarefas()
    }

    fun carregarTarefas() {
        carregarJob?.cancel()

        carregarJob = viewModelScope.launch {
            _uiState.value = UiState.Carregando

            try {
                dao.listarTarefas().collect { lista ->
                    _uiState.value = if (lista.isEmpty()) {
                        UiState.Vazio
                    } else {
                        UiState.Sucesso(lista)
                    }
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(
                    e.message ?: "Não foi possível carregar as tarefas."
                )
            }
        }
    }
}
