
package com.example.estudai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.estudai.data.AppDatabase
import com.example.estudai.data.Materia
import com.example.estudai.viewmodel.MateriaViewModel
import com.example.estudai.viewmodel.MateriaViewModelFactory
import com.example.estudai.viewmodel.UiState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase
            .getDatabase(applicationContext)
            .materiaDao()

        val factory = MateriaViewModelFactory(dao)

        val materiaViewModel = ViewModelProvider(
            this,
            factory
        )[MateriaViewModel::class.java]

        setContent {
            TelaMaterias(materiaViewModel)
        }
    }
}

@Composable
fun TelaMaterias(viewModel: MateriaViewModel) {
    val estado by viewModel.uiState.collectAsState()

    var nome by remember { mutableStateOf("") }
    var professor by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                stringResource(R.string.titulo_materias),
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = {
                    Text(stringResource(R.string.nome_materia))
                }
            )

            OutlinedTextField(
                value = professor,
                onValueChange = { professor = it },
                label = {
                    Text(stringResource(R.string.professor))
                }
            )

            OutlinedTextField(
                value = descricao,
                onValueChange = { descricao = it },
                label = {
                    Text(stringResource(R.string.descricao))
                }
            )

            Button(onClick = {
                if (nome.isNotBlank() && professor.isNotBlank()) {
                    viewModel.inserir(
                        Materia(
                            nome = nome,
                            professor = professor,
                            descricao = descricao
                        )
                    )
                    nome = ""
                    professor = ""
                    descricao = ""
                }
            }) {
                Text(stringResource(R.string.adicionar_materia))
            }

            Spacer(modifier = Modifier.height(20.dp))

            when (val estadoAtual = estado) {
                is UiState.Carregando -> {
                    CircularProgressIndicator()
                    Text(stringResource(R.string.carregando))
                }

                is UiState.Vazio -> {
                    Text(stringResource(R.string.lista_vazia))
                }

                is UiState.Erro -> {
                    Text(
                        stringResource(
                            R.string.erro,
                            estadoAtual.mensagem
                        )
                    )

                    Button(onClick = {
                        viewModel.tentarNovamente()
                    }) {
                        Text(stringResource(R.string.tentar_novamente))
                    }
                }

                is UiState.Sucesso<*> -> {
                    val materias = estadoAtual.dados as List<Materia>

                    materias.forEach { materia ->
                        Text("${materia.nome} - ${materia.professor}")
                        Text(materia.descricao)

                        TextButton(onClick = {
                            viewModel.excluir(materia)
                        }) {
                            Text(stringResource(R.string.excluir))
                        }

                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
