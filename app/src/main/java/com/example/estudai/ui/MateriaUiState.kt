package com.example.estudai.ui

import com.example.estudai.data.Materia

data class MateriaUiState(
    val materias: List<Materia> = emptyList(),
    val nome: String = "",
    val professor: String = "",
    val descricao: String = "",
    val carregando: Boolean = false,
    val erro: String? = null
)