
package com.example.estudai.ui

import com.example.estudai.data.HorarioEstudo
import com.example.estudai.data.Tarefa

data class RotinaUiState(
    val horarios: List<HorarioEstudo> = emptyList(),
    val tarefas: List<Tarefa> = emptyList(),
    val carregando: Boolean = false,
    val erro: String? = null
)
