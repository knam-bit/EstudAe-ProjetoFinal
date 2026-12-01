
package com.example.estudai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estudai.data.HorarioEstudo
import com.example.estudai.data.HorarioEstudoDao
import com.example.estudai.ui.UiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RotinaViewModel(
    private val dao: HorarioEstudoDao
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<List<HorarioEstudo>>>(UiState.Carregando)

    val uiState: StateFlow<UiState<List<HorarioEstudo>>> = _uiState

    private var carregarJob: Job? = null

    init {
        carregarRotina()
    }

    fun carregarRotina() {
        carregarJob?.cancel()

        carregarJob = viewModelScope.launch {
            _uiState.value = UiState.Carregando

            try {
                dao.listarTodos().collect { lista ->
                    _uiState.value = if (lista.isEmpty()) {
                        UiState.Vazio
                    } else {
                        UiState.Sucesso<List<HorarioEstudo>>(lista)
                    }
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(
                    e.message ?: "Não foi possível carregar a rotina."
                )
            }
        }
    }
}
