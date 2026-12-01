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
fun TelaMateriasScreen(
    viewModel: MateriaViewModel,
    onVoltar: () -> Unit = {}
) {
    var nome by remember { mutableStateOf("") }
    var professor by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf(false) }
    var materiaEditando by remember { mutableStateOf<Materia?>(null) }

    val estado by viewModel.uiState.collectAsState()
    val mensagemErro by viewModel.mensagemErro.collectAsState()

    val materias: List<Materia> = when (val resultado = estado) {
        is UiState.Sucesso -> resultado.itens
        else -> emptyList()
    }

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
                            letterSpacing = 3.sp,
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Bege)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(20.dp))

            Text(
                "Minhas matérias 📚",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Spacer(Modifier.height(6.dp))

            Text(
                "Organize suas disciplinas e acompanhe seus estudos.",
                fontSize = 14.sp,
                color = Cinza
            )

            Spacer(Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Marrom
                )
            ) {
                Column(Modifier.padding(22.dp)) {
                    Text(
                        "SUA JORNADA DE APRENDIZADO",
                        fontSize = 10.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold,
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
                        fontSize = 13.sp,
                        color = Color(0xFFE5DED4)
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "✦ Cada matéria é um novo aprendizado.",
                        color = Color(0xFFD5C5A9),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            Text(
                if (materiaEditando == null) "Adicionar matéria"
                else "Editar matéria",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = nome,
                onValueChange = {
                    nome = it
                    erro = false
                },
                label = { Text("Nome da matéria") },
                placeholder = { Text("Ex.: Matemática") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Verde,
                    focusedLabelColor = Verde,
                    cursorColor = Verde
                )
            )

            Spacer(Modifier.height(10.dp))

            OutlinedTextField(
                value = professor,
                onValueChange = {
                    professor = it
                    erro = false
                },
                label = { Text("Nome do professor") },
                placeholder = { Text("Ex.: Ana Silva") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Verde,
                    focusedLabelColor = Verde,
                    cursorColor = Verde
                )
            )

            if (erro) {
                Text(
                    "Preencha o nome da matéria e do professor.",
                    color = Color(0xFF9B5148),
                    fontSize = 12.sp
                )
            }

            mensagemErro?.let { mensagem ->
                Text(
                    mensagem,
                    color = Color(0xFF9B5148),
                    fontSize = 12.sp
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    if (nome.isNotBlank() && professor.isNotBlank()) {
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
                        erro = false
                        materiaEditando = null
                    } else {
                        erro = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                enabled = nome.isNotBlank() && professor.isNotBlank(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Marrom,
                    contentColor = Branco
                )
            ) {
                Text(
                    if (materiaEditando == null) "Cadastrar matéria"
                    else "Salvar alterações",
                    fontWeight = FontWeight.Bold
                )
            }

            if (materiaEditando != null) {
                TextButton(
                    onClick = {
                        nome = ""
                        professor = ""
                        materiaEditando = null
                        erro = false
                    }
                ) {
                    Text("Cancelar edição", color = Verde)
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Minhas matérias",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Text(
                "${materias.size} matéria(s) cadastrada(s)",
                fontSize = 13.sp,
                color = Cinza
            )

            Spacer(Modifier.height(12.dp))

            when (val resultado = estado) {
                UiState.Carregando -> {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Verde)
                    }
                }

                UiState.Vazio -> {
                    Text(
                        "📚 Nenhuma matéria cadastrada ainda.",
                        color = Cinza,
                        modifier = Modifier.padding(20.dp)
                    )
                }

                is UiState.Erro -> {
                    Column {
                        Text(
                            resultado.mensagem,
                            color = Color(0xFF9B5148)
                        )

                        TextButton(
                            onClick = { viewModel.carregarMaterias() }
                        ) {
                            Text("Tentar novamente", color = Verde)
                        }
                    }
                }

                is UiState.Sucesso -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(materias, key = { it.id }) { materia ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Branco
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("📚", fontSize = 24.sp)

                                    Spacer(Modifier.width(12.dp))

                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            materia.nome,
                                            fontWeight = FontWeight.Bold,
                                            color = Marrom
                                        )

                                        Text(
                                            "Professor: ${materia.professor}",
                                            color = Verde,
                                            fontSize = 13.sp
                                        )
                                    }

                                    Column {
                                        TextButton(
                                            onClick = {
                                                materiaEditando = materia
                                                nome = materia.nome
                                                professor = materia.professor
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
                }
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}