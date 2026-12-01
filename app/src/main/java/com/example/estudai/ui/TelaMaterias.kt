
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
import com.example.estudai.data.MateriaDao

// CORES DO ESTUDAE
private val Bege = Color(0xFFF5F1E9)
private val Marrom = Color(0xFF514238)
private val Verde = Color(0xFF77856B)
private val Branco = Color(0xFFFFFEFC)
private val Cinza = Color(0xFF827B72)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaMaterias(
    dao: MateriaDao,
    aoInserir: (Materia) -> Unit,
    aoExcluir: (Materia) -> Unit,
    aoAtualizar: (Materia) -> Unit,
    onVoltar: () -> Unit = {}
) {
    var nome by remember { mutableStateOf("") }
    var professor by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf(false) }

    var materiaEditando by remember {
        mutableStateOf<Materia?>(null)
    }

    val materias by dao.listarTodas()
        .collectAsState(initial = emptyList())

    Scaffold(
        containerColor = Bege,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ESTUDAÊ",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp,
                            color = Marrom
                        )

                        Text(
                            text = "Minhas matérias",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Marrom
                        )
                    }
                },
                navigationIcon = {
                    TextButton(onClick = onVoltar) {
                        Text(
                            text = "Voltar",
                            color = Verde
                        )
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

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Minhas matérias 📚",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Organize suas disciplinas e acompanhe seus estudos.",
                fontSize = 14.sp,
                color = Cinza,
                lineHeight = 21.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            // CARD PRINCIPAL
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
                        text = "SUA JORNADA DE APRENDIZADO",
                        fontSize = 10.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD9CDBB)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Conhecimento se constrói todos os dias.",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = Branco
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Cadastre suas matérias e organize melhor sua vida escolar.",
                        fontSize = 13.sp,
                        color = Color(0xFFE5DED4),
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "✦ Cada matéria é um novo aprendizado.",
                        color = Color(0xFFD5C5A9),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // CADASTRO
            Text(
                text = if (materiaEditando == null)
                    "Adicionar matéria"
                else
                    "Editar matéria",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Preencha as informações da disciplina.",
                fontSize = 13.sp,
                color = Cinza
            )

            Spacer(modifier = Modifier.height(16.dp))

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

            Spacer(modifier = Modifier.height(10.dp))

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
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Preencha o nome da matéria e do professor.",
                    color = Color(0xFF9B5148),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    // Fronteira: impede o cadastro quando o nome da matéria
// ou do professor está vazio ou contém apenas espaços.
                    if (nome.isNotBlank() && professor.isNotBlank()) {

                        val materiaAtual = materiaEditando

                        if (materiaAtual == null) {
                            aoInserir(
                                Materia(
                                    nome = nome.trim(),
                                    professor = professor.trim()
                                )
                            )
                        } else {
                            aoAtualizar(
                                materiaAtual.copy(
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
                    text = if (materiaEditando == null)
                        "Cadastrar matéria"
                    else
                        "Salvar alterações",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            if (materiaEditando != null) {
                TextButton(
                    onClick = {
                        nome = ""
                        professor = ""
                        erro = false
                        materiaEditando = null
                    }
                ) {
                    Text(
                        text = "Cancelar edição",
                        color = Verde
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // LISTA DE MATÉRIAS
            Text(
                text = "Minhas matérias",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Marrom
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "${materias.size} matéria(s) cadastrada(s)",
                fontSize = 13.sp,
                color = Cinza
            )

            Spacer(modifier = Modifier.height(16.dp))
    // Fronteira: quando ainda não existem matérias cadastradas,
// apresenta uma mensagem orientando o usuário a adicionar uma.
            if (materias.isEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Branco
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "📚",
                            fontSize = 32.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Nenhuma matéria cadastrada!",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Marrom
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Adicione suas matérias para começar a organizar seus estudos.",
                            fontSize = 13.sp,
                            color = Cinza
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // Fronteira: cada matéria utiliza seu próprio ID como chave,
// evitando confusão entre itens durante atualizações e exclusões.
                    items(
                        items = materias,
                        key = { it.id }
                    ) { materia ->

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
                                    .padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color(0xFFE7E9DE)
                                ) {
                                    Text(
                                        text = "📚",
                                        fontSize = 23.sp,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = materia.nome,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Marrom
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "Professor: ${materia.professor}",
                                        fontSize = 13.sp,
                                        color = Verde
                                    )
                                }

                                Column(
                                    horizontalAlignment = Alignment.End
                                ) {
                                    TextButton(
                                        onClick = {
                                            materiaEditando = materia
                                            nome = materia.nome
                                            professor = materia.professor
                                            erro = false
                                        }
                                    ) {
                                        Text(
                                            text = "Editar",
                                            color = Verde
                                        )
                                    }

                                    TextButton(
                                        onClick = {
                                            aoExcluir(materia)
                                            // Fronteira: se a matéria excluída estiver sendo editada,
// cancela a edição e limpa os campos para evitar dados antigos.
                                            if (materiaEditando?.id == materia.id) {
                                                materiaEditando = null
                                                nome = ""
                                                professor = ""
                                                erro = false
                                            }
                                        }
                                    ) {
                                        Text(
                                            text = "Excluir",
                                            color = Color(0xFF9B5148)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // FRASE FINAL
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFFE7E9DE)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "✦",
                        fontSize = 22.sp,
                        color = Verde
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Cada pequeno passo conta.",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Marrom
                    )

                    Text(
                        text = "Continue construindo seu futuro.",
                        fontSize = 13.sp,
                        color = Cinza
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
