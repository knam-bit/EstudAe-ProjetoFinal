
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
import com.example.estudai.data.Tarefa
import com.example.estudai.viewmodel.TarefaViewModel

private val BegeTarefas = Color(0xFFF5F1E9)
private val MarromTarefas = Color(0xFF514238)
private val VerdeTarefas = Color(0xFF77856B)
private val BrancoTarefas = Color(0xFFFFFEFC)
private val CinzaTarefas = Color(0xFF827B72)

@Composable
fun TelaTarefas(
    viewModel: TarefaViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    var titulo by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var dataEntrega by remember { mutableStateOf("") }
    var tarefaExcluir by remember { mutableStateOf<Tarefa?>(null) }

    val tarefas: List<Tarefa> = when (val estado = uiState) {
        is UiState.Sucesso -> estado.itens
        else -> emptyList()
    }

    val concluidas = tarefas.count { it.concluida }
    val pendentes = tarefas.size - concluidas

    val coresCampos = OutlinedTextFieldDefaults.colors(
        focusedTextColor = MarromTarefas,
        unfocusedTextColor = MarromTarefas,
        focusedLabelColor = VerdeTarefas,
        unfocusedLabelColor = MarromTarefas,
        focusedBorderColor = VerdeTarefas,
        unfocusedBorderColor = CinzaTarefas,
        cursorColor = VerdeTarefas,
        focusedPlaceholderColor = CinzaTarefas,
        unfocusedPlaceholderColor = CinzaTarefas
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(BegeTarefas),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(
                    "ESTUDAÊ",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdeTarefas,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    "Minhas tarefas",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MarromTarefas
                )

                Text(
                    "Organize suas atividades e acompanhe seu progresso.",
                    fontSize = 14.sp,
                    color = CinzaTarefas
                )
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ResumoTarefa("Total", tarefas.size)
                ResumoTarefa("Pendentes", pendentes)
                ResumoTarefa("Concluídas", concluidas)
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrancoTarefas
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        "Adicionar tarefa",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarromTarefas
                    )

                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = {
                            Text(
                                "Título da tarefa",
                                color = MarromTarefas
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = coresCampos
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = descricao,
                        onValueChange = { descricao = it },
                        label = {
                            Text(
                                "Descrição (opcional)",
                                color = MarromTarefas
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = coresCampos
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = dataEntrega,
                        onValueChange = { dataEntrega = it },
                        label = {
                            Text(
                                "Data de entrega (DD/MM/AAAA)",
                                color = MarromTarefas
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = coresCampos
                    )

                    Spacer(Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (titulo.isNotBlank()) {
                                val novaTarefa = Tarefa(
                                    titulo = titulo.trim(),
                                    descricao = descricao.trim(),
                                    dataEntrega = dataEntrega.trim(),
                                    concluida = false
                                )

                                viewModel.inserirTarefa(novaTarefa)

                                titulo = ""
                                descricao = ""
                                dataEntrega = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = titulo.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeTarefas
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            "Cadastrar tarefa",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        item {
            Text(
                "Lista de tarefas",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = MarromTarefas
            )
        }

        when (val estado = uiState) {
            UiState.Carregando -> {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(color = VerdeTarefas)

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Carregando tarefas...",
                            color = CinzaTarefas
                        )
                    }
                }
            }

            UiState.Vazio -> {
                item {
                    Text(
                        "Nenhuma tarefa cadastrada ainda.",
                        color = CinzaTarefas,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            }

            is UiState.Erro -> {
                item {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Não foi possível carregar as tarefas.",
                            color = MarromTarefas,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            estado.mensagem,
                            color = CinzaTarefas
                        )

                        Button(
                            onClick = {
                                viewModel.carregarTarefas()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdeTarefas
                            )
                        ) {
                            Text("Tentar novamente")
                        }
                    }
                }
            }

            is UiState.Sucesso -> {
                if (tarefas.isEmpty()) {
                    item {
                        Text(
                            "Nenhuma tarefa cadastrada ainda.",
                            color = CinzaTarefas
                        )
                    }
                } else {
                    items(
                        items = tarefas,
                        key = { it.id }
                    ) { tarefa ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = BrancoTarefas
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = tarefa.concluida,
                                        onCheckedChange = { marcada ->
                                            viewModel.atualizarTarefa(
                                                tarefa.copy(concluida = marcada)
                                            )
                                        },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = VerdeTarefas
                                        )
                                    )

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            tarefa.titulo,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MarromTarefas
                                        )

                                        Text(
                                            if (tarefa.concluida) "Concluída" else "Pendente",
                                            fontSize = 13.sp,
                                            color = VerdeTarefas
                                        )
                                    }
                                }

                                if (tarefa.descricao.isNotBlank()) {
                                    Text(
                                        tarefa.descricao,
                                        color = CinzaTarefas,
                                        modifier = Modifier.padding(
                                            start = 12.dp,
                                            top = 4.dp
                                        )
                                    )
                                }

                                if (tarefa.dataEntrega.isNotBlank()) {
                                    Text(
                                        "Entrega: ${tarefa.dataEntrega}",
                                        color = CinzaTarefas,
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(
                                            start = 12.dp,
                                            top = 4.dp
                                        )
                                    )
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    TextButton(
                                        onClick = {
                                            tarefaExcluir = tarefa
                                        }
                                    ) {
                                        Text(
                                            "Excluir",
                                            color = Color.Red
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                "Cada tarefa concluída é um passo a mais rumo aos seus objetivos.",
                color = CinzaTarefas,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }

    tarefaExcluir?.let { tarefa ->
        AlertDialog(
            onDismissRequest = {
                tarefaExcluir = null
            },
            title = {
                Text(
                    "Excluir tarefa?",
                    color = MarromTarefas
                )
            },
            text = {
                Text(
                    "Deseja excluir a tarefa \"${tarefa.titulo}\"?",
                    color = MarromTarefas
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.excluirTarefa(tarefa)
                        tarefaExcluir = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeTarefas
                    )
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tarefaExcluir = null
                    }
                ) {
                    Text(
                        "Cancelar",
                        color = MarromTarefas
                    )
                }
            },
            containerColor = BrancoTarefas
        )
    }
}

@Composable
private fun RowScope.ResumoTarefa(
    titulo: String,
    quantidade: Int
) {
    Card(
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BrancoTarefas
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                titulo,
                color = CinzaTarefas,
                fontSize = 12.sp
            )

            Text(
                quantidade.toString(),
                color = MarromTarefas,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
