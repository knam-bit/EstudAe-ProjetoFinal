
package com.example.estudai

import android.os.Bundle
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.estudai.data.AppDatabase
import com.example.estudai.data.HorarioEstudoDao
import com.example.estudai.data.MateriaDao
import com.example.estudai.data.TarefaDao
import com.example.estudai.ui.TelaInicial
import com.example.estudai.ui.TelaMaterias
import com.example.estudai.ui.TelaRotina
import com.example.estudai.ui.TelaTarefas
import com.example.estudai.ui.theme.EstudaiTheme
import com.example.estudai.viewmodel.MateriaViewModel
import com.example.estudai.viewmodel.TarefaViewModel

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

        val database = AppDatabase.getDatabase(applicationContext)

        setContent {
            EstudaiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    EstudaiApp(
                        materiaDao = database.materiaDao(),
                        horarioDao = database.horarioEstudoDao(),
                        tarefaDao = database.tarefaDao()
                    )
                }
            }
        }
    }
}

@Composable
fun EstudaiApp(
    materiaDao: MateriaDao,
    horarioDao: HorarioEstudoDao,
    tarefaDao: TarefaDao
) {
    var telaAtual by remember {
        mutableStateOf(Tela.INICIO)
    }

    val materiaViewModel: MateriaViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {
                if (modelClass.isAssignableFrom(MateriaViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return MateriaViewModel(materiaDao) as T
                }

                throw IllegalArgumentException("ViewModel desconhecido")
            }
        }
    )

    val tarefaViewModel: TarefaViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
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
    )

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
            when (telaAtual) {
                Tela.INICIO -> {
                    TelaInicial()
                }

                Tela.MATERIAS -> {
                    TelaMaterias(
                        viewModel = materiaViewModel,
                        onVoltar = {
                            telaAtual = Tela.INICIO
                        }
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
                        viewModel = tarefaViewModel
                    )
                }
            }
        }
    }
}
