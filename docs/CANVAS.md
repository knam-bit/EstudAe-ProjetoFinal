🎯 Canvas do Projeto Final — App Android
Projeto: Estudae
Turma: 3º ano — Ensino Médio
Grupo: 6
Data de preenchimento: 30/09/2026
Última atualização: 01/12/2026
Entrega final: 10/12/2026

🧩 Bloco 1 — Nome e pitch do app
Nome do app: Estudae

Pitch em uma frase:
"O Estudae ajuda estudantes a organizar seus horários, matérias e tarefas de estudo sem precisar usar anotações espalhadas ou vários aplicativos."

😖 Bloco 2 — Problema
- Estudantes têm dificuldade para organizar o tempo entre diferentes matérias, atividades e provas.
- Horários e tarefas podem ser esquecidos quando ficam anotados em lugares diferentes.
Como esse problema é resolvido hoje (sem o app)?
- Os estudantes utilizam cadernos, agendas, aplicativos de notas ou tentam memorizar seus horários e tarefas.
👥 Bloco 3 — Público-alvo
- Perfil principal: estudantes, principalmente alunos do Ensino Médio, que precisam organizar sua rotina de estudos.
- Quando/onde usam: em casa, na escola ou em qualquer momento em que precisem planejar ou consultar seus estudos.
- Uma pessoa real que testaria o app: um estudante de fora do grupo, convidado posteriormente para testar o .apk.
💡 Bloco 4 — Solução em uma tela
- A tela principal lista: os próximos horários de estudo e as tarefas pendentes, conforme os dados cadastrados e disponibilizados pelo aplicativo.
- A ação principal do usuário é: adicionar uma matéria, um horário de estudo ou uma tarefa.
- Depois de agir, o usuário vê: o novo item organizado na tela correspondente e, quando integrado à rotina, na visualização dos estudos.
✅ Bloco 5 — Funcionalidades do MVP
#	Funcionalidade	Essencial?	Responsável principal
F1	Cadastrar e visualizar matérias	Sim	Ana Beatriz Costa
F2	Cadastrar e visualizar horários de estudo	Sim	Ikalimony Helissa
F3	Cadastrar, visualizar e concluir tarefas	Sim	Ketsoanny Nathielly
F4	Visualizar a rotina de estudos	Sim	Larissa Vitoria da Silva B3
F5	Tela inicial, navegação e padronização da interface	Sim	Larissa Vitoria da Silva B3


A tela inicial, a navegação e o padrão visual que sustentam F1–F4 ficam com Larissa Vitoria da Silva B3 (ver Bloco 9).
Importante: o responsável principal coordena e explica aquela parte, mas todos os integrantes programam e revisam o projeto.

🚫 Bloco 6 — Fora do escopo
Para manter o projeto dentro do prazo, o Estudae não terá nesta versão:
- ❌ Login ou cadastro de usuários.
- ❌ Notificações e alarmes.
- ❌ Sincronização com Google Agenda ou outros serviços.
- ❌ Inteligência artificial para criar automaticamente o cronograma.
- ❌ Sistema de mensagens ou interação entre usuários.
⚙️ Bloco 7 — Caminho técnico
Tecnologia escolhida
- [x] Opção A — Room: dados salvos no próprio celular.
- [ ] Opção B — Retrofit
- [ ] Opção C — Desafio
Por que Room?
O Estudae precisa armazenar localmente as matérias, horários e tarefas do estudante. O Room permite que esses dados continuem disponíveis no aplicativo depois que ele for fechado.
Bibliotecas e recursos utilizados
- Kotlin
- Jetpack Compose
- Material 3
- Room
- KSP
- Kotlin Coroutines
- Flow
Observação: a opção técnica definida neste Canvas é o armazenamento local com Room. Retrofit não está marcado como tecnologia escolhida para esta versão. A lista de dependências deve continuar sendo conferida com os arquivos Gradle do projeto.

Organização dos dados
O aplicativo trabalha com três tipos principais de dados:
- Materia — representa as matérias cadastradas.
- HorarioEstudo — representa os horários de estudo.
- Tarefa — representa as tarefas cadastradas e seu estado de conclusão.
As operações de acesso aos dados são organizadas em DAOs do Room. A implementação deve ser conferida nos arquivos MateriaDao, HorarioEstudoDao e TarefaDao, além de AppDatabase.
Tratamento de erros
Pode falhar:
- Salvamento ou leitura de informações no banco de dados.
- Tentativa de salvar um formulário com campos obrigatórios vazios.
O usuário vê a mensagem:
"Não foi possível salvar. Verifique os dados e tente novamente."

🎨 Bloco 8 — Identidade visual
Item	Definição do grupo
Nome exibido (strings.xml)	Estudae
Cor principal (Color.kt)	#6C4CCF
Ideia do ícone	Livro aberto combinado com um relógio, representando estudo e organização do tempo
namespace / pacote do aplicativo	com.example.estudai
applicationId	com.example.estudai
Versão inicial	1.0 (versionCode 1)


Identidade
A identidade visual será jovem, simples e organizada, utilizando elementos relacionados a estudo, planejamento e tempo. A interface utiliza Jetpack Compose e Material 3 para manter os componentes visuais padronizados.
Conferência técnica: os valores de namespace, applicationId, versão e cor devem permanecer iguais aos definidos nos arquivos atuais do projeto. O pacote com.example.estudai é o utilizado no código apresentado pela equipe; confirmar também o applicationId no app/build.gradle.kts antes da entrega.

👤 Bloco 9 — Equipe, papéis e riscos
Divisão da equipe
Integrante	Papel principal	Responsável por	Entregas
Larissa Vitoria da Silva B3	Dev / interface, navegação, rotina, testes e documentação técnica	Tela inicial, navegação entre telas, padronização visual com Compose e Material 3, visualização da rotina, integração das telas, testes, capturas de tela em docs/telas/ e revisão da documentação técnica	Tela inicial, componentes visuais, navegação, rotina integrada, testes e documentação revisada
Ana Beatriz Costa	Dev / matérias e dados	Cadastro de matérias, entidade, DAO e banco Room, integração com a interface e tratamento de erros de persistência	Cadastro de matérias e persistência local
Ketsoanny Nathielly	Dev / tarefas e documentação	Cadastro e conclusão de tarefas, persistência com Room, README.md, PRD.md e docs/USO_DE_IA.md, acompanhamento dos commits	Tarefas funcionais e documentação atualizada
Ikalimony Helissa	Dev / horários de estudo	Cadastro de horários (matéria, dia e horário), listagem e integração com Room alinhada com Ana	Horários cadastrados e exibidos corretamente


Todos programam. A divisão define quem acompanha e responde principalmente por cada parte, não quem trabalha sozinho. As responsabilidades podem ser ajustadas conforme os combinados mais recentes da equipe.

Dependências entre as partes
Grupo	Dependência
Ana Beatriz + Ketsoanny + Ikalimony	Matérias, tarefas, horários e armazenamento no Room
Larissa	Integração das telas, navegação, visualização da rotina e padronização visual
Toda a equipe	Rotina integrada, testes, revisão e correções


As partes podem ser feitas em paralelo, combinando antes os nomes das classes e os dados que cada tela vai receber.
Registro no GitHub
Cada integrante cria Issues para suas tarefas e trabalha em uma branch própria. Como o professor avalia o histórico de commits, cada integrante deve registrar suas próprias alterações.

Padrão de branches:
- feature/nome-da-funcionalidade
Padrão de mensagens de commit:
- feat: para novas funcionalidades.
- fix: para correções.
- docs: para alterações na documentação.
Integrante	Branch sugerida
Larissa	feature/tela-inicial
Ana Beatriz	feature/cadastro-materias
Ketsoanny	feature/cadastro-tarefas
Ikalimony	feature/horarios-estudo
Larissa	feature/visualizar-rotina


As branches acima são sugestões de organização. A equipe deve conferir os nomes das branches realmente criadas no GitHub e evitar criar branches duplicadas para a mesma atividade.

Riscos e planos B
Risco	Plano B
Dificuldade na implementação do Room	Reduzir a quantidade de dados e priorizar as funcionalidades essenciais
Integração das partes causar erros	Fazer commits pequenos, testar cada funcionalidade e revisar o código antes da integração
Alguma funcionalidade ficar atrasada	Priorizar as F1–F4 e retirar qualquer funcionalidade extra
Problemas no build ou APK	Manter versões estáveis e testar o projeto a cada marco


🤖 Bloco 10 — Acordo de trabalho com IA
A implementação poderá utilizar o Gemini no Android Studio, mas os integrantes serão responsáveis por compreender, revisar e testar o código gerado. O uso de IA deve ser registrado em docs/USO_DE_IA.md, conforme as regras do grupo.
Três regras do nosso AGENTS.md
1. A IA deve seguir o escopo definido no CANVAS.md e no PRD.md e não criar funcionalidades não aprovadas pelo grupo.
2. Nenhum código gerado pela IA será aceito sem que o integrante responsável leia, teste e compreenda a alteração.
3. A IA não deve adicionar bibliotecas, modificar a arquitetura ou alterar tecnologias do projeto sem autorização do grupo.
Combinados do grupo
- [x] Ninguém clica Accept no Agent Mode sem ler a mudança inteira.
- [x] Quem aceitou o código escreve o comentário de fronteira do arquivo.
- [x] Antes de cada marco, revisamos juntos: alguém aqui não entende alguma parte?
- [x] Nenhuma chave de API ou senha vai para o prompt.
- [x] Cada integrante deve testar sua alteração antes do commit.
- [x] Cada integrante deve saber explicar as partes do código pelas quais ficou responsável.
Como vamos garantir que todos entendem tudo
O integrante responsável por cada funcionalidade deverá apresentar a implementação aos demais integrantes, explicando o funcionamento antes da integração. Os outros integrantes poderão revisar o código e fazer perguntas antes do commit ou merge.
🗓️ Bloco 11 — Marcos até 10/12
Marco	Prazo	Como se comprova no GitHub	Foco da equipe
M1 — Canvas preenchido + repositório criado	16/09	CANVAS.md no main	Todas
M2 — PRD aprovado + telas rascunhadas	30/09	PRD.md + imagens em docs/	Todas
M3 — Funcionalidade base rodando	21/10	Tela principal lista dados + 1 ação + try/catch	Todas (14–18/10: finalizar telas principais e cadastros)
M4 — Dados completos com Room e erros tratados	11/11	Commits da camada de dados	Ana, Ketsoanny e Ikalimony (22/10–11/11)
M5 — Identidade visual + .apk de release testado	25/11	Ícone, cores e .apk testado por 2 pessoas de fora	Larissa, com todas (12–25/11)
M6 — .aab + material de loja + README.md	02/12	Pasta loja/ + README.md completo	Ketsoanny e Larissa, com todas (26/11–02/12)
Entrega e apresentação	10/12	Tag v1.0 no repositório	Todas (03–10/12: correções finais, tag, Release e apresentação)


Situação dos marcos: os prazos e critérios planejados foram preservados. A conclusão de cada marco deve ser confirmada pelas evidências no GitHub, pelos arquivos entregues e pelos testes realizados; este Canvas não marca automaticamente os marcos como concluídos.

🏁 Bloco 12 — Definição de pronto
O grupo considerará o Estudae pronto quando:
- [x] O app abre e não fecha sozinho depois de 5 minutos de uso.
- [ ] A tela principal mostra dados reais salvos no Room.
- [x] O usuário consegue cadastrar e visualizar horários de estudo.
- [x] O usuário consegue cadastrar, visualizar e concluir tarefas.
- [x] A ação principal funciona e o resultado aparece na tela.
- [x] Os dados continuam disponíveis depois que o aplicativo é fechado e aberto novamente.
- [ ] Quando algo falha, aparece uma mensagem clara — o app não quebra.
- [x] O app possui nome, ícone e identidade visual próprios.
- [ ] Duas pessoas de fora do grupo instalaram o .apk e conseguiram utilizá-lo sem explicação.
- [x] O README.md explica o que o app faz, como foi desenvolvido e como gerar o build.
- [x] O docs/USO_DE_IA.md e o AGENTS.md estão preenchidos.
- [x] Cada integrante consegue abrir o projeto e fazer uma pequena alteração sozinho.
- [ ] Todo arquivo necessário possui o comentário de fronteira escrito pelo grupo.
- [x] As alterações estão commitadas e integradas na branch principal conforme o fluxo combinado pela equipe.
- [ ] A versão final foi conferida e está pronta para a entrega e apresentação.
✍️ Validação do professor
	
Data	
Situação	( ) Aprovado    ( ) Aprovado com ajustes    ( ) Refazer
Observações	
