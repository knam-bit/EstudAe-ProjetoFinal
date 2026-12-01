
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
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

private val BegeTarefas = Color(0xFFF5F1E9)
private val MarromTarefas = Color(0xFF514238)
private val VerdeTarefas = Color(0xFF77856B)
private val BrancoTarefas = Color(0xFFFFFEFC)
private val CinzaTarefas = Color(0xFF827B72)

@Composable
fun TelaTarefas(
    dao: TarefaDao,
    modifier: Modifier = Modifier
) {
    var carregando by remember { mutableStateOf(true) }
    var erro by remember { mutableStateOf<String?>(null) }
    var tarefas by remember { mutableStateOf<List<Tarefa>>(emptyList()) }
    var tentativa by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()

    var titulo by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var dataEntrega by remember { mutableStateOf("") }
    var tarefaExcluir by remember { mutableStateOf<Tarefa?>(null) }

    // Fronteira: inicia uma nova consulta quando o DAO muda
// ou quando o usuário solicita uma nova tentativa.
    LaunchedEffect(dao, tentativa) {
        carregando = true
        erro = null

        dao.listarTarefas()
            .onStart {
                carregando = true
            }

            // Fronteira: captura falhas na consulta ao banco de dados
// e apresenta uma mensagem em vez de interromper a tela.
            .catch { exception ->
                erro = exception.message ?: "Erro ao carregar tarefas."
                carregando = false
            }
            .collect { lista ->
                tarefas = lista
                erro = null
                carregando = false
            }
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
                    Text(
                        text = "Total",
                        color = CinzaTarefas,
                        fontSize = 12.sp
                    )
                    Text(
                        text = tarefas.size.toString(),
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
                    Text(
                        text = "Pendentes",
                        color = CinzaTarefas,
                        fontSize = 12.sp
                    )
                    Text(
                        text = pendentes.toString(),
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
                    Text(
                        text = "Concluídas",
                        color = CinzaTarefas,
                        fontSize = 12.sp
                    )
                    Text(
                        text = concluidas.toString(),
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
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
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
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VerdeTarefas,
                        focusedLabelColor = VerdeTarefas
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição (opcional)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VerdeTarefas,
                        focusedLabelColor = VerdeTarefas
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = dataEntrega,
                    onValueChange = { dataEntrega = it },
                    label = { Text("Data de entrega (DD/MM/AAAA)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = VerdeTarefas,
                        focusedLabelColor = VerdeTarefas
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {

                        // Fronteira: impede o cadastro de tarefas sem título.
                        if (titulo.isNotBlank()) {
                            val novaTarefa = Tarefa(
                                titulo = titulo.trim(),
                                descricao = descricao.trim(),
                                dataEntrega = dataEntrega.trim(),
                                concluida = false
                            )

                            scope.launch {
                                dao.inserir(novaTarefa)
                            }

                            titulo = ""
                            descricao = ""
                            dataEntrega = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = titulo.isNotBlank(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeTarefas
                    )
                ) {
                    Text(
                        text = "Cadastrar tarefa",
                        fontWeight = FontWeight.Bold
                    )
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

        // Fronteira: apresenta um estado específico para carregamento,
// erro, lista vazia ou tarefas disponíveis.
        when {
            carregando -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        color = VerdeTarefas
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Carregando tarefas...",
                        color = CinzaTarefas
                    )
                }
            }

            erro != null -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = BrancoTarefas
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Não foi possível carregar as tarefas.",
                            color = MarromTarefas,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = erro ?: "",
                            color = CinzaTarefas,
                            fontSize = 12.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { tentativa++ },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdeTarefas
                            )
                        ) {
                            Text("Tentar novamente")
                        }
                    }
                }
            }

            // Fronteira: informa quando ainda não existem tarefas cadastradas.
            tarefas.isEmpty() -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = BrancoTarefas
                    )
                ) {
                    Text(
                        text = "Nenhuma tarefa cadastrada ainda.",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        color = CinzaTarefas
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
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
                                            scope.launch {
                                                dao.atualizar(
                                                    tarefa.copy(
                                                        concluida = marcada
                                                    )
                                                )
                                            }
                                        },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = VerdeTarefas
                                        )
                                    )

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            text = tarefa.titulo,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MarromTarefas
                                        )

                                        Text(
                                            text = if (tarefa.concluida) {
                                                "Concluída"
                                            } else {
                                                "Pendente"
                                            },
                                            fontSize = 13.sp,
                                            color = VerdeTarefas
                                        )
                                    }
                                }
                                // Fronteira: exibe a descrição somente quando ela foi preenchida.
                                if (tarefa.descricao.isNotBlank()) {
                                    Text(
                                        text = tarefa.descricao,
                                        color = CinzaTarefas,
                                        modifier = Modifier.padding(
                                            start = 12.dp,
                                            top = 4.dp
                                        )
                                    )
                                }
                                // Fronteira: exibe a data de entrega somente quando informada.
                                if (tarefa.dataEntrega.isNotBlank()) {
                                    Text(
                                        text = "Entrega: ${tarefa.dataEntrega}",
                                        color = CinzaTarefas,
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(
                                            start = 12.dp,
                                            top = 4.dp
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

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
                                            text = "Excluir",
                                            color = VerdeTarefas
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Fronteira: só apresenta a confirmação quando existe
// uma tarefa selecionada para exclusão.
    tarefaExcluir?.let { tarefa ->
        AlertDialog(
            onDismissRequest = {
                tarefaExcluir = null
            },
            title = {
                Text(
                    text = "Excluir tarefa?",
                    color = MarromTarefas
                )
            },
            text = {
                Text(
                    text = "Deseja excluir a tarefa \"${tarefa.titulo}\"?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            dao.excluir(tarefa)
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
                TextButton(
                    onClick = {
                        tarefaExcluir = null
                    }
                ) {
                    Text(
                        text = "Cancelar",
                        color = MarromTarefas
                    )
                }
            },
            containerColor = BrancoTarefas
        )
    }
}
