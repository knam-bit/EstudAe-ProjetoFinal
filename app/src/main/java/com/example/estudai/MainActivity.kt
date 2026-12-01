
package com.example.estudai

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.estudai.data.AppDatabase
import com.example.estudai.data.HorarioEstudoDao
import com.example.estudai.data.Materia
import com.example.estudai.data.MateriaDao
import com.example.estudai.data.TarefaDao
import com.example.estudai.ui.TelaInicial
import com.example.estudai.ui.TelaMaterias
import com.example.estudai.ui.TelaRotina
import com.example.estudai.ui.TelaTarefas
import com.example.estudai.ui.theme.EstudaiTheme
import com.example.estudai.viewmodel.TarefaViewModel
import kotlinx.coroutines.launch

private enum class Tela(
    val titulo: String,
    val simbolo: String
) {
    INICIO("Início", "🏠"),
    MATERIAS("Matérias", "📚"),
    ROTINA("Rotina", "🗓"),
    TAREFAS("Tarefas", "✓")
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
// Fronteira: obtém a instância do banco de dados
// para disponibilizar os DAOs utilizados pelo aplicativo.
        val database = AppDatabase.getDatabase(applicationContext)

        val materiaDao = database.materiaDao()
        val horarioDao = database.horarioEstudoDao()
        val tarefaDao = database.tarefaDao()

        val tarefaViewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(
                    modelClass: Class<T>
                ): T {
                    if (modelClass.isAssignableFrom(TarefaViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return TarefaViewModel(tarefaDao) as T
                    }

                    throw IllegalArgumentException("ViewModel desconhecido")
                }
            }
        )[TarefaViewModel::class.java]

        setContent {
            EstudaiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    EstudaiApp(
                        dao = materiaDao,
                        horarioDao = horarioDao,
                        tarefaDao = tarefaDao,
                        tarefaViewModel = tarefaViewModel,

                        aoInserirMateria = { materia ->
                            lifecycleScope.launch {

                                // Fronteira: captura falhas durante a gravação da matéria
// e informa o usuário sem encerrar o aplicativo.
                                try {
                                    materiaDao.inserir(materia)
                                } catch (exception: Exception) {
                                    mostrarErro(
                                        "Não foi possível salvar a matéria. Tente novamente."
                                    )
                                }
                            }
                        },

                        aoExcluirMateria = { materia ->
                            lifecycleScope.launch {

                                // Fronteira: trata possíveis falhas na exclusão
// e apresenta uma mensagem ao usuário.
                                try {
                                    materiaDao.excluir(materia)
                                } catch (exception: Exception) {
                                    mostrarErro(
                                        "Não foi possível excluir a matéria. Tente novamente."
                                    )
                                }
                            }
                        },

                        aoAtualizarMateria = { materia ->
                            lifecycleScope.launch {

                                /// Fronteira: captura falhas na atualização dos dados
// e evita que a exceção interrompa o fluxo da interface.
                                try {
                                    materiaDao.atualizar(materia)
                                } catch (exception: Exception) {
                                    mostrarErro(
                                        "Não foi possível atualizar a matéria. Tente novamente."
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }
    }

    private fun mostrarErro(mensagem: String) {
        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show()
    }
}

@Composable
fun EstudaiApp(
    dao: MateriaDao,
    horarioDao: HorarioEstudoDao,
    tarefaDao: TarefaDao,
    tarefaViewModel: TarefaViewModel,
    aoInserirMateria: (Materia) -> Unit,
    aoExcluirMateria: (Materia) -> Unit,
    aoAtualizarMateria: (Materia) -> Unit
) {
    var telaAtual by remember {
        mutableStateOf(Tela.INICIO)
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tela.values().forEach { tela ->
                    NavigationBarItem(
                        selected = telaAtual == tela,
                        onClick = {
                            telaAtual = tela
                        },
                        icon = {
                            Text(tela.simbolo)
                        },
                        label = {
                            Text(tela.titulo)
                        }
                    )
                }
            }
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Fronteira: direciona o usuário para a tela correspondente
// à opção selecionada na navegação inferior.
            when (telaAtual) {

                Tela.INICIO -> {
                    TelaInicial()
                }

                Tela.MATERIAS -> {
                    TelaMaterias(
                        dao = dao,
                        aoInserir = aoInserirMateria,
                        aoExcluir = aoExcluirMateria,
                        aoAtualizar = aoAtualizarMateria
                    )
                }

                Tela.ROTINA -> {
                    TelaRotina(
                        dao = horarioDao,
                        onVoltar = {
                            telaAtual = Tela.INICIO
                        }
                    )
                }

                Tela.TAREFAS -> {
                    TelaTarefas(
                        dao = tarefaDao,
                        viewModel = tarefaViewModel
                    )
                }
            }
        }
    }
}
