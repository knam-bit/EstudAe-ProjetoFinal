
package com.example.estudai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.estudai.data.Materia
import com.example.estudai.data.MateriaDao
import com.example.estudai.ui.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class MateriaViewModel(
    private val dao: MateriaDao
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<List<Materia>>>(UiState.Carregando)

    val uiState: StateFlow<UiState<List<Materia>>> = _uiState

    private val _mensagemErro = MutableStateFlow<String?>(null)
    val mensagemErro: StateFlow<String?> = _mensagemErro

    private var carregarJob: Job? = null

    init {
        carregarMaterias()
    }

    fun carregarMaterias() {
        carregarJob?.cancel()

        carregarJob = viewModelScope.launch {
            _uiState.value = UiState.Carregando

            dao.listarTodas()
                .catch { erro ->
                    _uiState.value = UiState.Erro(
                        erro.message ?: "Não foi possível carregar as matérias."
                    )
                }
                .collect { lista ->
                    _uiState.value = if (lista.isEmpty()) {
                        UiState.Vazio
                    } else {
                        UiState.Sucesso(lista)
                    }
                }
        }
    }

    fun inserirMateria(materia: Materia) {
        viewModelScope.launch {
            try {
                dao.inserir(materia)
                _mensagemErro.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _mensagemErro.value =
                    e.message ?: "Não foi possível cadastrar a matéria."
            }
        }
    }

    fun excluirMateria(materia: Materia) {
        viewModelScope.launch {
            try {
                dao.excluir(materia)
                _mensagemErro.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _mensagemErro.value =
                    e.message ?: "Não foi possível excluir a matéria."
            }
        }
    }

    fun atualizarMateria(materia: Materia) {
        viewModelScope.launch {
            try {
                dao.atualizar(materia)
                _mensagemErro.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _mensagemErro.value =
                    e.message ?: "Não foi possível atualizar a matéria."
            }
        }
    }
}
