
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
import com.example.estudai.data.TarefaDao
import com.example.estudai.viewmodel.TarefaViewModel
import kotlinx.coroutines.launch

private val BegeTarefas = Color(0xFFF5F1E9)
private val MarromTarefas = Color(0xFF514238)
private val VerdeTarefas = Color(0xFF77856B)
private val BrancoTarefas = Color(0xFFFFFEFC)
private val CinzaTarefas = Color(0xFF827B72)

@Composable
fun TelaTarefas(
    dao: TarefaDao,
    viewModel: TarefaViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()

    var titulo by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var dataEntrega by remember { mutableStateOf("") }
    var tarefaExcluir by remember { mutableStateOf<Tarefa?>(null) }

    val tarefas = when (val estado = uiState) {
        is UiState.Sucesso -> estado.itens
        else -> emptyList()
    }

    val concluidas = tarefas.count { it.concluida }
    val pendentes = tarefas.size - concluidas

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BegeTarefas)
            .padding(16.dp)
    ) {
        Text(
            text = "ESTUDAÊ",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeTarefas,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Minhas tarefas",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MarromTarefas
        )

        Text(
            text = "Organize suas atividades e acompanhe seu progresso.",
            fontSize = 14.sp,
            color = CinzaTarefas
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrancoTarefas
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Total", color = CinzaTarefas, fontSize = 12.sp)
                    Text(
                        tarefas.size.toString(),
                        color = MarromTarefas,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrancoTarefas
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pendentes", color = CinzaTarefas, fontSize = 12.sp)
                    Text(
                        pendentes.toString(),
                        color = VerdeTarefas,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BrancoTarefas
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Concluídas", color = CinzaTarefas, fontSize = 12.sp)
                    Text(
                        concluidas.toString(),
                        color = VerdeTarefas,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = BrancoTarefas
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Adicionar tarefa",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MarromTarefas
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título da tarefa") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição (opcional)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = dataEntrega,
                    onValueChange = { dataEntrega = it },
                    label = { Text("Data de entrega (DD/MM/AAAA)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (titulo.isNotBlank()) {
                            val novaTarefa = Tarefa(
                                titulo = titulo.trim(),
                                descricao = descricao.trim(),
                                dataEntrega = dataEntrega.trim(),
                                concluida = false
                            )

                            scope.launch {
                                try {
                                    dao.inserir(novaTarefa)
                                } catch (_: Exception) {
                                    viewModel.carregarTarefas()
                                }
                            }

                            titulo = ""
                            descricao = ""
                            dataEntrega = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = titulo.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeTarefas
                    )
                ) {
                    Text("Cadastrar tarefa", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Lista de tarefas",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = MarromTarefas
        )

        Spacer(modifier = Modifier.height(10.dp))

        when (val estado = uiState) {
            UiState.Carregando -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(color = VerdeTarefas)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Carregando tarefas...", color = CinzaTarefas)
                }
            }

            is UiState.Erro -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = BrancoTarefas
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Não foi possível carregar as tarefas.",
                            color = MarromTarefas,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            estado.mensagem,
                            color = CinzaTarefas,
                            fontSize = 12.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { viewModel.carregarTarefas() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdeTarefas
                            )
                        ) {
                            Text("Tentar novamente")
                        }
                    }
                }
            }

            UiState.Vazio -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = BrancoTarefas
                    )
                ) {
                    Text(
                        "Nenhuma tarefa cadastrada ainda.",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        color = CinzaTarefas
                    )
                }
            }

            is UiState.Sucesso -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(
                        items = estado.itens,
                        key = { it.id }
                    ) { tarefa ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = BrancoTarefas
                            )
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = tarefa.concluida,
                                        onCheckedChange = { marcada ->
                                            scope.launch {
                                                dao.atualizar(
                                                    tarefa.copy(concluida = marcada)
                                                )
                                            }
                                        },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = VerdeTarefas
                                        )
                                    )

                                    Column(modifier = Modifier.weight(1f)) {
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
                                        onClick = { tarefaExcluir = tarefa }
                                    ) {
                                        Text("Excluir", color = VerdeTarefas)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    tarefaExcluir?.let { tarefa ->
        AlertDialog(
            onDismissRequest = { tarefaExcluir = null },
            title = {
                Text("Excluir tarefa?", color = MarromTarefas)
            },
            text = {
                Text("Deseja excluir a tarefa \"${tarefa.titulo}\"?")
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            try {
                                dao.excluir(tarefa)
                            } catch (_: Exception) {
                                viewModel.carregarTarefas()
                            }
                        }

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
                TextButton(onClick = { tarefaExcluir = null }) {
                    Text("Cancelar", color = MarromTarefas)
                }
            },
            containerColor = BrancoTarefas
        )
    }
}
