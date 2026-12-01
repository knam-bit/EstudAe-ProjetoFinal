package com.example.estudai.ui

import com.example.estudai.data.Tarefa

data class TarefaUiState(
    val tarefas: List<Tarefa> = emptyList(),
    val carregando: Boolean = false,
    val erro: String? = null
)
