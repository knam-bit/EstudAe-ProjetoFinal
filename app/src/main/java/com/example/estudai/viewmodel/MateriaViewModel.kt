
package com.example.estudai.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.estudai.data.Materia
import com.example.estudai.data.MateriaDao
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MateriaViewModel(
    private val dao: MateriaDao
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<List<Materia>>>(UiState.Carregando)

    val uiState: StateFlow<UiState<List<Materia>>> =
        _uiState.asStateFlow()

    init {
        carregarMaterias()
    }

    fun carregarMaterias() {
        viewModelScope.launch {
            _uiState.value = UiState.Carregando

            try {
                dao.listarTodas().collect { materias ->
                    _uiState.value = if (materias.isEmpty()) {
                        UiState.Vazio
                    } else {
                        UiState.Sucesso(materias)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(
                    e.message ?: "Erro ao carregar matérias."
                )
            }
        }
    }

    fun tentarNovamente() {
        carregarMaterias()
    }

    fun inserir(materia: Materia) {
        viewModelScope.launch {
            try {
                dao.inserir(materia)
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(
                    e.message ?: "Erro ao adicionar matéria."
                )
            }
        }
    }

    fun excluir(materia: Materia) {
        viewModelScope.launch {
            try {
                dao.excluir(materia)
            } catch (e: Exception) {
                _uiState.value = UiState.Erro(
                    e.message ?: "Erro ao excluir matéria."
                )
            }
        }
    }
}

class MateriaViewModelFactory(
    private val dao: MateriaDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MateriaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MateriaViewModel(dao) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}
