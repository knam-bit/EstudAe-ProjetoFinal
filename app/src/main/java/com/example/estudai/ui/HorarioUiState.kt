package com.example.estudai.ui

import com.example.estudai.data.HorarioEstudo

data class HorarioUiState(
    val horarios: List<HorarioEstudo> = emptyList(),
    val carregando: Boolean = false,
    val erro: String? = null
)