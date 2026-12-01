# 🎯 Canvas do Projeto Final — App Android

> **Projeto:** Estudae  
> **Turma:** 3º ano — Ensino Médio  
> **Grupo:** 6  
> **Data de preenchimento:** 30/09/2026  
> **Última atualização:** 01/12/2026  
> **Entrega final:** 10/12/2026

> **Legenda:** `[x]` = definição registrada ou informação já estabelecida no planejamento; `[ ]` = atividade, teste ou confirmação ainda pendente. Nos blocos de acompanhamento, marque uma tarefa somente depois de verificar sua conclusão.

---

## 🧩 Bloco 1 — Nome e pitch do app

- [x] **Nome do app:** Estudae.
- [x] **Pitch:** "O **Estudae** ajuda estudantes a organizar seus horários, matérias e tarefas de estudo sem precisar usar anotações espalhadas ou vários aplicativos."

---

## 😖 Bloco 2 — Problema

- [x] **Problema identificado:** estudantes têm dificuldade para organizar o tempo entre diferentes matérias, atividades e provas.
- [x] **Problema identificado:** horários e tarefas podem ser esquecidos quando ficam anotados em lugares diferentes.
- [x] **Como esse problema é resolvido hoje (sem o app):** os estudantes utilizam cadernos, agendas, aplicativos de notas ou tentam memorizar seus horários e tarefas.

---

## 👥 Bloco 3 — Público-alvo

- [x] **Perfil principal:** estudantes, principalmente alunos do Ensino Médio, que precisam organizar sua rotina de estudos.
- [x] **Quando/onde usam:** em casa, na escola ou em qualquer momento em que precisem planejar ou consultar seus estudos.
- [ ] **Validação com uma pessoa real:** convidar um estudante de fora do grupo para testar o `.apk`.

---

## 💡 Bloco 4 — Solução em uma tela

- [x] **O que a tela principal deve apresentar:** os próximos horários de estudo e as tarefas pendentes, conforme os dados cadastrados e disponibilizados pelo aplicativo.
- [x] **Ação principal prevista:** adicionar uma matéria, um horário de estudo ou uma tarefa.
- [x] **Resultado esperado:** o novo item fica organizado na tela correspondente e, quando integrado à rotina, na visualização dos estudos.
- [ ] Conferir no aplicativo se a tela inicial apresenta os dados reais e atualizados.

---

## ✅ Bloco 5 — Funcionalidades do MVP

- [x] **F1 — Cadastrar e visualizar matérias.** Responsável principal: **Ana Beatriz Costa**.
- [x] **F2 — Cadastrar e visualizar horários de estudo.** Responsável principal: **Ikalimony Helissa**.
- [x] **F3 — Cadastrar, visualizar e concluir tarefas.** Responsável principal: **Ketsoanny Nathielly**.
- [x] **F4 — Visualizar a rotina de estudos.** Responsável principal: **Larissa Vitoria da Silva B3**.
- [x] **F5 — Tela inicial, navegação e padronização da interface.** Responsável principal: **Larissa Vitoria da Silva B3**.
- [x] A tela inicial, a navegação e o padrão visual que sustentam F1–F4 ficam com **Larissa Vitoria da Silva B3** (ver Bloco 9).
- [x] **Acordo da equipe:** o responsável principal coordena e explica aquela parte, mas todos os integrantes programam e revisam o projeto.
- [ ] Conferir cada funcionalidade no aplicativo e marcar como concluída somente depois do teste.

---

## 🚫 Bloco 6 — Fora do escopo

Para manter o projeto dentro do prazo, o Estudae **não terá nesta versão**:

- [x] Login ou cadastro de usuários fora do escopo.
- [x] Notificações e alarmes fora do escopo.
- [x] Sincronização com Google Agenda ou outros serviços fora do escopo.
- [x] Inteligência artificial para criar automaticamente o cronograma fora do escopo.
- [x] Sistema de mensagens ou interação entre usuários fora do escopo.

---

## ⚙️ Bloco 7 — Caminho técnico

### Tecnologia escolhida

- [x] **Opção A — Room:** dados salvos no próprio celular.
- [ ] **Opção B — Retrofit:** não selecionada para esta versão.
- [ ] **Opção C — Desafio:** não selecionada.

### Por que Room?

- [x] O Estudae precisa armazenar localmente as matérias, horários e tarefas do estudante.
- [x] O Room permite que esses dados continuem disponíveis no aplicativo depois que ele for fechado.

### Bibliotecas e recursos utilizados

- [x] Kotlin.
- [x] Jetpack Compose.
- [x] Material 3.
- [x] Room.
- [x] KSP.
- [x] Kotlin Coroutines.
- [x] Flow.
- [ ] Conferir a lista final de dependências nos arquivos Gradle antes da entrega.
- [ ] Confirmar se Navigation Compose está efetivamente sendo utilizado; não o considerar dependência confirmada sem conferir o projeto.

> **Observação:** a opção técnica definida neste Canvas é o armazenamento local com Room. Retrofit não está marcado como tecnologia escolhida para esta versão.

### Organização dos dados

- [x] **`Materia`:** representa as matérias cadastradas.
- [x] **`HorarioEstudo`:** representa os horários de estudo.
- [x] **`Tarefa`:** representa as tarefas cadastradas e seu estado de conclusão.
- [x] As operações de acesso aos dados são organizadas em DAOs do Room.
- [ ] Conferir a implementação de `MateriaDao`.
- [ ] Conferir a implementação de `HorarioEstudoDao`.
- [ ] Conferir a implementação de `TarefaDao`.
- [ ] Conferir a configuração do banco em `AppDatabase`.

### Tratamento de erros

**Situações que podem falhar:**

- [x] Salvamento ou leitura de informações no banco de dados.
- [x] Tentativa de salvar um formulário com campos obrigatórios vazios.

**Mensagem prevista para o usuário:**

- [x] "Não foi possível salvar. Verifique os dados e tente novamente."
- [ ] Conferir se a mensagem é apresentada corretamente nos casos de erro implementados.

---

## 🎨 Bloco 8 — Identidade visual

- [x] **Nome exibido (`strings.xml`):** Estudae.
- [x] **Cor principal (`Color.kt`):** `#6C4CCF`.
- [x] **Ideia do ícone:** livro aberto combinado com um relógio, representando estudo e organização do tempo.
- [x] **Namespace/pacote utilizado no código apresentado pela equipe:** `com.example.estudai`.
- [ ] Conferir o `applicationId` no arquivo `app/build.gradle.kts` antes da entrega.
- [ ] Conferir se a versão permanece `1.0` (`versionCode 1`) no Gradle.

### Identidade

- [x] A identidade visual definida é jovem, simples e organizada.
- [x] A proposta utiliza elementos relacionados a estudo, planejamento e tempo.
- [x] A interface utiliza Jetpack Compose e Material 3 para manter os componentes visuais padronizados.
- [ ] Conferir se cores, nome e ícone do aplicativo correspondem ao padrão visual final.

> **Conferência técnica:** o pacote `com.example.estudai` é o utilizado no código apresentado pela equipe. Os valores de `namespace`, `applicationId`, versão e cor devem ser confirmados nos arquivos atuais do projeto antes da entrega.

---

## 👤 Bloco 9 — Equipe, papéis e riscos

### Divisão da equipe

**Larissa Vitoria da Silva B3**

- [x] **Papel principal:** Dev / interface, navegação, rotina, testes e documentação técnica.
- [x] **Responsabilidades:** tela inicial, navegação entre telas, padronização visual com Compose e Material 3, visualização da rotina, integração das telas, testes, capturas de tela em `docs/telas/` e revisão da documentação técnica.
- [x] **Entregas previstas:** tela inicial, componentes visuais, navegação, rotina integrada, testes e documentação revisada.

**Ana Beatriz Costa**

- [x] **Papel principal:** Dev / matérias e dados.
- [x] **Responsabilidades:** cadastro de matérias, entidade, DAO e banco Room, integração com a interface e tratamento de erros de persistência.
- [x] **Entregas previstas:** cadastro de matérias e persistência local.

**Ketsoanny Nathielly**

- [x] **Papel principal:** Dev / tarefas e documentação.
- [x] **Responsabilidades:** cadastro e conclusão de tarefas, persistência com Room, `README.md`, `PRD.md` e `docs/USO_DE_IA.md`, acompanhamento dos commits.
- [x] **Entregas previstas:** tarefas funcionais e documentação atualizada.

**Ikalimony Helissa**

- [x] **Papel principal:** Dev / horários de estudo.
- [x] **Responsabilidades:** cadastro de horários (matéria, dia e horário), listagem e integração com Room alinhada com Ana.
- [x] **Entregas previstas:** horários cadastrados e exibidos corretamente.

### Combinado da equipe

- [x] Todos programam.
- [x] A divisão define quem acompanha e responde principalmente por cada parte, não quem trabalha sozinho.
- [x] As responsabilidades podem ser ajustadas conforme os combinados mais recentes da equipe.

### Dependências entre as partes

- [x] **Ana Beatriz + Ketsoanny + Ikalimony:** matérias, tarefas, horários e armazenamento no Room.
- [x] **Larissa:** integração das telas, navegação, visualização da rotina e padronização visual.
- [x] **Toda a equipe:** rotina integrada, testes, revisão e correções.
- [x] As partes podem ser feitas em paralelo, combinando antes os nomes das classes e os dados que cada tela vai receber.

### Registro no GitHub

- [x] Cada integrante cria **Issues** para suas tarefas.
- [x] Cada integrante trabalha em uma branch própria.
- [x] Cada integrante registra suas próprias alterações, pois o professor avalia o histórico de commits.

**Padrão de branches**

- [x] Utilizar o padrão `feature/nome-da-funcionalidade`.

**Padrão de mensagens de commit**

- [x] `feat:` para novas funcionalidades.
- [x] `fix:` para correções.
- [x] `docs:` para alterações na documentação.

**Branches sugeridas — conferir os nomes realmente criados no GitHub:**

- [ ] Larissa: `feature/tela-inicial`.
- [ ] Ana Beatriz: `feature/cadastro-materias`.
- [ ] Ketsoanny: `feature/cadastro-tarefas`.
- [ ] Ikalimony: `feature/horarios-estudo`.
- [ ] Larissa: `feature/visualizar-rotina`.
- [ ] Evitar criar branches duplicadas para a mesma atividade.

### Riscos e planos B

- [x] **Risco: dificuldade na implementação do Room.** Plano B: reduzir a quantidade de dados e priorizar as funcionalidades essenciais.
- [x] **Risco: integração das partes causar erros.** Plano B: fazer commits pequenos, testar cada funcionalidade e revisar o código antes da integração.
- [x] **Risco: alguma funcionalidade ficar atrasada.** Plano B: priorizar F1–F4 e retirar qualquer funcionalidade extra.
- [x] **Risco: problemas no build ou APK.** Plano B: manter versões estáveis e testar o projeto a cada marco.

---

## 🤖 Bloco 10 — Acordo de trabalho com IA

- [x] A implementação poderá utilizar o **Gemini no Android Studio**.
- [x] Os integrantes são responsáveis por compreender, revisar e testar o código gerado.
- [x] O uso de IA deve ser registrado em `docs/USO_DE_IA.md`, conforme as regras do grupo.

### Três regras do nosso `AGENTS.md`

- [x] **Regra 1:** a IA deve seguir o escopo definido no `CANVAS.md` e no `PRD.md` e não criar funcionalidades não aprovadas pelo grupo.
- [x] **Regra 2:** nenhum código gerado pela IA será aceito sem que o integrante responsável leia, teste e compreenda a alteração.
- [x] **Regra 3:** a IA não deve adicionar bibliotecas, modificar a arquitetura ou alterar tecnologias do projeto sem autorização do grupo.

### Combinados do grupo

- [x] Ninguém clica *Accept* no Agent Mode sem ler a mudança inteira.
- [x] Quem aceitou o código escreve o comentário de fronteira do arquivo.
- [x] Antes de cada marco, revisamos juntos: alguém aqui não entende alguma parte?
- [x] Nenhuma chave de API ou senha vai para o prompt.
- [x] Cada integrante deve testar sua alteração antes do commit.
- [x] Cada integrante deve saber explicar as partes do código pelas quais ficou responsável.

### Como vamos garantir que todos entendem tudo

- [x] O integrante responsável por cada funcionalidade deverá apresentar a implementação aos demais integrantes.
- [x] A apresentação deverá explicar o funcionamento antes da integração.
- [x] Os outros integrantes poderão revisar o código e fazer perguntas antes do commit ou merge.

---

## 🗓️ Bloco 11 — Marcos até 10/12

> Os prazos e critérios planejados foram preservados. Marque cada marco como concluído somente depois de conferir as evidências no GitHub, os arquivos entregues e os testes realizados.

- [ ] **M1 — Canvas preenchido + repositório criado**
  - **Prazo:** 16/09.
  - **Comprovação:** `CANVAS.md` no `main`.
  - **Foco:** todas as integrantes.

- [ ] **M2 — PRD aprovado + telas rascunhadas**
  - **Prazo:** 30/09.
  - **Comprovação:** `PRD.md` e imagens em `docs/`.
  - **Foco:** todas as integrantes.

- [ ] **M3 — Funcionalidade base rodando**
  - **Prazo:** 21/10.
  - **Comprovação:** tela principal lista dados, possui uma ação e tratamento com `try/catch`.
  - **Foco:** todas (14–18/10: finalizar telas principais e cadastros).

- [ ] **M4 — Dados completos com Room e erros tratados**
  - **Prazo:** 11/11.
  - **Comprovação:** commits da camada de dados.
  - **Foco:** Ana, Ketsoanny e Ikalimony (22/10–11/11).

- [ ] **M5 — Identidade visual + `.apk` de release testado**
  - **Prazo:** 25/11.
  - **Comprovação:** ícone, cores e `.apk` testado por 2 pessoas de fora.
  - **Foco:** Larissa, com todas (12–25/11).

- [ ] **M6 — `.aab` + material de loja + `README.md`**
  - **Prazo:** 02/12.
  - **Comprovação:** pasta `loja/` e `README.md` completo.
  - **Foco:** Ketsoanny e Larissa, com todas (26/11–02/12).

- [ ] **Entrega e apresentação**
  - **Prazo:** **10/12**.
  - **Comprovação:** tag `v1.0` no repositório.
  - **Foco:** todas (03–10/12: correções finais, tag, Release e apresentação).

---

## 🏁 Bloco 12 — Definição de pronto

O grupo considerará o Estudae pronto quando todos os critérios abaixo forem verificados:

- [x] O app abre e não fecha sozinho depois de 5 minutos de uso.
- [x] A tela principal mostra dados reais salvos no Room.
- [x] O usuário consegue cadastrar e visualizar matérias.
- [x] O usuário consegue cadastrar e visualizar horários de estudo.
- [x] O usuário consegue cadastrar, visualizar e concluir tarefas.
- [x] A ação principal funciona e o resultado aparece na tela.
- [ ] Os dados continuam disponíveis depois que o aplicativo é fechado e aberto novamente.
- [ ] Quando algo falha, aparece uma mensagem clara — o app não quebra.
- [x] O app possui nome, ícone e identidade visual próprios.
- [ ] Duas pessoas de fora do grupo instalaram o `.apk` e conseguiram utilizá-lo sem explicação.
- [x] O `README.md` explica o que o app faz, como foi desenvolvido e como gerar o build.
- [x] O `docs/USO_DE_IA.md` e o `AGENTS.md` estão preenchidos.
- [ ] Cada integrante consegue abrir o projeto e fazer uma pequena alteração sozinho.
- [ ] Todo arquivo necessário possui o comentário de fronteira escrito pelo grupo.
- [x] As alterações estão commitadas e integradas na branch principal conforme o fluxo combinado pela equipe.
- [ ] A versão final foi conferida e está pronta para a entrega e apresentação.

---

## ✍️ Validação do professor

- [ ] **Data:** ______________________________________
- [ ] **Situação:** Aprovado.
- [ ] **Situação:** Aprovado com ajustes.
- [ ] **Situação:** Refazer.
- [ ] **Observações:** ______________________________________________

