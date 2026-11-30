package com.example.estudai.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.estudai.data.Tarefa
import com.example.estudai.data.TarefaDao
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart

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

    // Mensagem de erro ao salvar tarefa
    var mensagemErroSalvar by remember {
        mutableStateOf<String?>(null)
    }

    // Observa as tarefas e trata os estados.
    LaunchedEffect(dao, tentativa) {
        carregando = true
        erro = null

        dao.listarTarefas()
            .onStart {
                carregando = true
            }
            .catch {
                // Mensagem fixa: o usuário não deve ver o texto técnico da exceção.
                erro = "Não foi possível carregar as tarefas. Tente novamente."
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
            .padding(16.dp)
    ) {
        Text(
            text = "Minhas tarefas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Total: ${tarefas.size} | " +
                    "Pendentes: $pendentes | Concluídas: $concluidas",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = {
                titulo = it
                mensagemErroSalvar = null
            },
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

        Spacer(modifier = Modifier.height(8.dp))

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
                        mensagemErroSalvar = null

                        try {
                            dao.inserir(novaTarefa)

                            titulo = ""
                            descricao = ""
                            dataEntrega = ""

                        } catch (exception: Exception) {
                            mensagemErroSalvar =
                                "Não foi possível salvar a tarefa. Tente novamente."
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = titulo.isNotBlank()
        ) {
            Text("Cadastrar tarefa")
        }

        // Exibe erro ao salvar
        if (mensagemErroSalvar != null) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = mensagemErroSalvar ?: "",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Lista de tarefas",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ESTADO 1: CARREGANDO
        if (carregando) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator()

                Spacer(modifier = Modifier.height(8.dp))

                Text("Carregando tarefas...")
            }
        }

        // ESTADO 2: ERRO
        else if (erro != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = erro ?: "",
                    color = MaterialTheme.colorScheme.error
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        tentativa++
                    }
                ) {
                    Text("Tentar novamente")
                }
            }
        }

        // ESTADO 3: VAZIO
        else if (tarefas.isEmpty()) {
            Text(
                text = "Nenhuma tarefa cadastrada ainda.",
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }

        // ESTADO 4: SUCESSO
        else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = tarefas,
                    key = { it.id }
                ) { tarefa ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = tarefa.concluida,
                                    onCheckedChange = { marcada ->
                                        scope.launch {
                                            try {
                                                dao.atualizar(
                                                    tarefa.copy(
                                                        concluida = marcada
                                                    )
                                                )
                                            } catch (exception: Exception) {
                                                erro = "Não foi possível atualizar a tarefa."
                                            }
                                        }
                                    }
                                )

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = tarefa.titulo,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text(
                                        text = if (tarefa.concluida) {
                                            "Concluída"
                                        } else {
                                            "Pendente"
                                        }
                                    )
                                }
                            }

                            if (tarefa.descricao.isNotBlank()) {
                                Text(text = tarefa.descricao)
                            }

                            if (tarefa.dataEntrega.isNotBlank()) {
                                Text(
                                    text = "Entrega: ${tarefa.dataEntrega}"
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                OutlinedButton(
                                    onClick = {
                                        tarefaExcluir = tarefa
                                    }
                                ) {
                                    Text("Excluir")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // DIÁLOGO DE EXCLUSÃO
    tarefaExcluir?.let { tarefa ->
        AlertDialog(
            onDismissRequest = {
                tarefaExcluir = null
            },
            title = {
                Text("Excluir tarefa?")
            },
            text = {
                Text(
                    "Deseja excluir a tarefa \"${tarefa.titulo}\"?"
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            try {
                                dao.excluir(tarefa)
                            } catch (exception: Exception) {
                                erro = "Não foi possível excluir a tarefa."
                            }
                        }

                        tarefaExcluir = null
                    }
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
                    Text("Cancelar")
                }
            }
        )
    }
}