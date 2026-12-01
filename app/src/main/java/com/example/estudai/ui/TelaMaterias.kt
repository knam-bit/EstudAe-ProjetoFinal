
package com.example.estudai.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.estudai.data.Materia
import com.example.estudai.viewmodel.MateriaViewModel

private val Bege = Color(0xFFF5F1E9)
private val Marrom = Color(0xFF514238)
private val Verde = Color(0xFF77856B)
private val Branco = Color(0xFFFFFEFC)
private val Cinza = Color(0xFF827B72)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaMaterias(
    viewModel: MateriaViewModel,
    onVoltar: () -> Unit = {}
) {
    var nome by remember { mutableStateOf("") }
    var professor by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf(false) }
    var materiaEditando by remember { mutableStateOf<Materia?>(null) }

    val estado by viewModel.uiState.collectAsState()
    val mensagemErro by viewModel.mensagemErro.collectAsState()

    val coresCampos = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Marrom,
        unfocusedTextColor = Marrom,
        focusedLabelColor = Verde,
        unfocusedLabelColor = Marrom,
        focusedBorderColor = Verde,
        unfocusedBorderColor = Cinza,
        cursorColor = Verde,
        focusedPlaceholderColor = Cinza,
        unfocusedPlaceholderColor = Cinza
    )

    Scaffold(
        containerColor = Bege,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "ESTUDAÊ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Marrom
                        )
                        Text(
                            "Minhas matérias",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Marrom
                        )
                    }
                },
                navigationIcon = {
                    TextButton(onClick = onVoltar) {
                        Text("Voltar", color = Verde)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Bege
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Bege),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Text(
                        "Minhas matérias 📚",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        color = Marrom
                    )

                    Text(
                        "Organize suas disciplinas e acompanhe seus estudos.",
                        fontSize = 14.sp,
                        color = Cinza
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Marrom
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {
                        Text(
                            "SUA JORNADA DE APRENDIZADO",
                            color = Color(0xFFD9CDBB)
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            "Conhecimento se constrói todos os dias.",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = Branco
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "Cadastre suas matérias e organize melhor sua vida escolar.",
                            color = Color(0xFFE5DED4)
                        )
                    }
                }
            }

            item {
                Text(
                    if (materiaEditando == null) {
                        "Adicionar matéria"
                    } else {
                        "Editar matéria"
                    },
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Marrom
                )
            }

            item {
                OutlinedTextField(
                    value = nome,
                    onValueChange = {
                        nome = it
                        erro = false
                    },
                    label = {
                        Text("Nome da matéria", color = Marrom)
                    },
                    placeholder = {
                        Text("Ex.: Matemática")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = coresCampos
                )
            }

            item {
                OutlinedTextField(
                    value = professor,
                    onValueChange = {
                        professor = it
                        erro = false
                    },
                    label = {
                        Text("Nome do professor", color = Marrom)
                    },
                    placeholder = {
                        Text("Ex.: Maria")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = coresCampos
                )
            }

            if (erro) {
                item {
                    Text(
                        "Preencha o nome da matéria e do professor.",
                        color = Color(0xFF9B5148)
                    )
                }
            }

            if (mensagemErro != null) {
                item {
                    Text(
                        mensagemErro ?: "",
                        color = Color(0xFF9B5148)
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        if (nome.isBlank() || professor.isBlank()) {
                            erro = true
                        } else {
                            val atual = materiaEditando

                            if (atual == null) {
                                viewModel.inserirMateria(
                                    Materia(
                                        nome = nome.trim(),
                                        professor = professor.trim()
                                    )
                                )
                            } else {
                                viewModel.atualizarMateria(
                                    atual.copy(
                                        nome = nome.trim(),
                                        professor = professor.trim()
                                    )
                                )
                            }

                            nome = ""
                            professor = ""
                            materiaEditando = null
                            erro = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Verde
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        if (materiaEditando == null) {
                            "Cadastrar matéria"
                        } else {
                            "Salvar alterações"
                        },
                        color = Branco
                    )
                }
            }

            if (materiaEditando != null) {
                item {
                    TextButton(
                        onClick = {
                            nome = ""
                            professor = ""
                            materiaEditando = null
                            erro = false
                        }
                    ) {
                        Text("Cancelar edição", color = Marrom)
                    }
                }
            }

            item {
                Text(
                    when (val atual = estado) {
                        is UiState.Sucesso ->
                            "${atual.itens.size} matéria(s) cadastrada(s)"
                        else -> "Suas matérias"
                    },
                    color = Cinza
                )
            }

            when (val atual = estado) {
                UiState.Carregando -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Verde)
                        }
                    }
                }

                UiState.Vazio -> {
                    item {
                        Text(
                            "Nenhuma matéria cadastrada!",
                            color = Marrom
                        )
                    }
                }

                is UiState.Erro -> {
                    item {
                        Column {
                            Text(
                                atual.mensagem,
                                color = Color(0xFF9B5148)
                            )

                            Button(
                                onClick = {
                                    viewModel.carregarMaterias()
                                }
                            ) {
                                Text("Tentar novamente")
                            }
                        }
                    }
                }

                is UiState.Sucesso -> {
                    items(
                        items = atual.itens,
                        key = { it.id }
                    ) { materia ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = Branco
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        materia.nome,
                                        fontWeight = FontWeight.Bold,
                                        color = Marrom
                                    )

                                    Text(
                                        "Professor: ${materia.professor}",
                                        color = Verde
                                    )
                                }

                                TextButton(
                                    onClick = {
                                        materiaEditando = materia
                                        nome = materia.nome
                                        professor = materia.professor
                                        erro = false
                                    }
                                ) {
                                    Text("Editar", color = Verde)
                                }

                                TextButton(
                                    onClick = {
                                        viewModel.excluirMateria(materia)

                                        if (materiaEditando?.id == materia.id) {
                                            materiaEditando = null
                                            nome = ""
                                            professor = ""
                                        }
                                    }
                                ) {
                                    Text(
                                        "Excluir",
                                        color = Color(0xFF9B5148)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    "Cada pequeno passo conta. Continue construindo seu futuro.",
                    color = Cinza
                )
            }
        }
    }
}
