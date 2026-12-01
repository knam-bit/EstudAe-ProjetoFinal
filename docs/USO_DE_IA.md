# Registro de Uso de Inteligência Artificial — EstudAê

Este registro é obrigatório. Cada vez que a equipe utilizar Inteligência Artificial de forma relevante, deverá registrar a atividade na tabela.

As regras gerais de utilização estão documentadas no arquivo `AGENTS.md`.

## 1. Ferramentas utilizadas

| Ferramenta | Para quê |
|---|---|
| Gemini (Android Studio / Agent Mode) | Auxílio na escrita, organização e revisão do código durante o desenvolvimento do aplicativo. |
| ChatGPT | Auxílio na criação, organização, explicação, revisão e correção de código, documentação e resolução de problemas do projeto. |
| Claude | Auxílio na identificação e correção de erros, análise do código e revisão geral do projeto, incluindo a conferência com o Manual do Projeto Final. |

## 2. Como a equipe utiliza a IA

- A IA auxilia na escrita e organização do código, mas a equipe revisa, testa e compreende as alterações antes de aceitá-las.
- As tarefas são divididas em pequenas solicitações.
- Cada alteração aceita deve ser registrada em um commit próprio, sempre que possível.
- Nenhuma chave ou senha deve ser enviada para ferramentas de IA.
- As alterações sugeridas pela IA precisam ser conferidas pela equipe antes de serem integradas ao projeto.
- A equipe utiliza a IA como ferramenta de apoio, não como substituta do desenvolvimento e da tomada de decisões.
- As respostas das ferramentas são analisadas e adaptadas à estrutura real do EstudAê.
- Quando uma sugestão não corresponde à organização ou às necessidades do aplicativo, ela deve ser corrigida ou descartada.

## 3. Registro de uso de Inteligência Artificial

| Data | Integrante | O que pedimos à IA | O que a IA gerou | O que aceitamos / mudamos | Testado? | Commit |
|---|---|---|---|---|---|---|
| 07/10/2026 | Ketsoanny | Auxiliar na elaboração do PRD do EstudAe. | Apoio na organização dos requisitos e objetivos do aplicativo. | Elaborei e organizei o documento conforme a proposta do projeto. | Não se aplica | Não se aplica |
| 07/10/2026 | Ketsoanny | Auxiliar na elaboração do Canvas do projeto. | Apoio na estruturação das informações e do planejamento. | Organizei o Canvas conforme a proposta do EstudAe. | Não se aplica | Não se aplica |
| 07/10/2026 | Ketsoanny | Auxiliar na elaboração do README. | Sugestões de estrutura e descrição do aplicativo. | Elaborei e ajustei a documentação do projeto. | Não se aplica | Não se aplica |
| 07/10/2026 | Ketsoanny | Auxiliar na criação do AGENTS.md. | Apoio na organização das instruções do projeto. | Organizei o arquivo conforme as necessidades do repositório. | Não se aplica | Não se aplica |
| 07/10/2026 | Ketsoanny | Criar o projeto no Android Studio. | Orientações para configuração e organização inicial. | Criei o projeto e iniciei sua estrutura no Android Studio. | Sim | Verificar no Git |
| 07/10/2026 | Ketsoanny | Organizar os pacotes e a estrutura inicial do aplicativo. | Orientações para estruturar os componentes do projeto. | Iniciei a organização, mas parte do boilerplate permaneceu pendente. | Parcial | Verificar no Git |
| 07/10/2026 | Ketsoanny | Planejar a entidade de tarefas e horários. | Apoio na definição da estrutura de dados. | Desenvolvi a entidade, mas preciso confirmar o commit correspondente. | Verificar | Verificar no Git |
| 21/10/2026 | Ketsoanny | Configurar Room, Retrofit, Navigation, NavTarget e os pacotes do projeto. | Orientações e trechos de código para configurar a arquitetura. | A configuração do boilerplate não foi totalmente concluída. | Parcial | Verificar no Git |
| 21/10/2026 | Ikalimony Helissa Melo da Silva | Criar a tela de tarefas e horários. | Estrutura da interface em Kotlin para organizar tarefas e horários. | Desenvolvi e adaptei a tela de tarefas à estrutura do EstudAe. | Verificar | Verificar no Git |
| 21/10/2026 | Ketsoanny | Criar ou ajustar a entidade de tarefas e horários. | Estrutura de dados para representar tarefas e horários. | Desenvolvi a entidade, mas preciso confirmar se foi registrada em um commit. | Verificar | Verificar no Git |
| 21/10/2026 | Ikalimony Helissa Melo da Silva | Testar o aplicativo EstudAe. | Orientações para verificar o funcionamento das telas e identificar possíveis erros. | Fui responsável por testar o aplicativo, verificar seu funcionamento e identificar possíveis problemas. | Sim | Verificar no Git |
| 21/10/2026 | Ana Beatriz | Criar a entidade Materia com Room. | Classe Materia.kt com ID, nome, professor e descrição. | Aceitamos a estrutura da entidade para armazenar as matérias. | Sim | Verificar no Git |
| 21/10/2026 | Ana Beatriz | Criar o DAO para gerenciar as matérias. | Classe MateriaDao.kt com operações para inserir, consultar, atualizar e excluir matérias. | Utilizamos as operações necessárias para gerenciar as matérias no banco de dados. | Sim | Verificar no Git |
| 21/10/2026 | Ana Beatriz | Configurar o banco de dados Room. | Classe AppDatabase.kt e configuração das dependências no Gradle. | Mantivemos a configuração compatível com a estrutura do aplicativo. | Sim | Verificar no Git |
| 21/10/2026 | Ana Beatriz | Criar e integrar a tela de matérias. | Tela TelaMaterias.kt integrada ao MainActivity.kt. | Adaptamos a tela à estrutura existente do aplicativo. | Sim | f659125 |
| 21/10/2026 | Larissa Vitoria da Silva | Criar a tela inicial do EstudAe. | Arquivo TelaInicial.kt com a interface inicial do aplicativo. | Criamos um arquivo separado para organizar a tela inicial. | Verificar | Verificar no Git |
| 21/10/2026 | Larissa Vitoria da Silva | Organizar o MainActivity.kt. | Código para inicializar o aplicativo e organizar a exibição das telas. | Adaptamos a atividade principal para integrar as telas. | Verificar | Verificar no Git |
| 21/10/2026 | Larissa Vitoria da Silva | Separar as telas do aplicativo em arquivos Kotlin. | Arquivos TelaRotina.kt e TelaTarefas.kt. | Organizamos as telas separadamente para facilitar a manutenção. | Verificar | Verificar no Git |
| 21/10/2026 | Larissa Vitoria da Silva | Implementar a navegação entre as telas. | Estrutura de navegação entre Matérias, Rotina e Tarefas. | Adaptamos a navegação à organização do projeto. | Verificar | Verificar no Git |
| 21/10/2026 | Larissa Vitoria da Silva | Organizar e enviar as alterações do Android Studio para o GitHub. | Orientações e comandos Git para adicionar arquivos, criar commits e sincronizar a branch main. | Preparamos e enviamos alterações ao repositório remoto. | Verificar | Verificar no Git |
| 22/10/2026 | Larissa Vitoria da Silva | Verificar o estado das alterações e sincronizar o projeto com o GitHub. | Orientações para conferir o Git, atualizar as alterações remotas e enviar os commits. | Sincronizamos as alterações com o repositório remoto e confirmamos o envio pelo terminal. | Parcial | 25303ad |
| 22/10/2026 | Larissa Vitoria da Silva | Revisar a organização das telas e a navegação do EstudAe. | Orientações para verificar MainActivity.kt, TelaInicial.kt, TelaRotina.kt e TelaTarefas.kt. | Identificamos a necessidade de confirmar se as telas de rotina e tarefas estão implementadas e se os arquivos duplicados foram removidos. | Pendente | Verificar no Git |
| 22/10/2026 | Larissa Vitoria da Silva | Atualizar o registro de uso de IA do projeto. | Sugestões para documentar as atividades realizadas, os resultados e os testes pendentes. | Organizamos os registros das atividades e identificamos o que ainda precisa ser validado. | Parcial | Verificar no Git |
| 27/10/2026 | Ana Beatriz | Implementar a edição de matérias. | Inclusão da opção de editar uma matéria, alterar os campos e salvar as modificações. | Integramos a atualização dos dados ao DAO e à tela de matérias. | Sim | d18e693 |
| 27/10/2026 | Ana Beatriz | Integrar a atualização de matérias ao MainActivity.kt. | Encaminhamento da função de atualização para o DAO utilizando lifecycleScope e corrotinas. | Adaptamos a atividade principal para permitir a atualização das matérias no banco de dados. | Sim | d18e693 |
| 27/10/2026 | Ana Beatriz | Resolver conflito de integração entre as alterações locais e as atualizações do GitHub. | Orientações para revisar o conflito no MainActivity.kt durante o rebase da branch main. | Mantivemos a integração das telas de Matérias, Rotina e Tarefas e a função de atualização de matérias. | Parcial | Rebase em andamento; confirmar no Git |
| 27/10/2026 | Ikalimony Helissa Melo da Silva | Criar e organizar a tela inicial do EstudAe. | Auxílio na criação da TelaInicial.kt com imagem de capa, mensagem de boas-vindas e opções para Matérias, Horários, Tarefas e Rotina. | Desenvolvemos e organizamos a interface inicial conforme a estrutura do projeto. | Parcial | Verificar no Git |
| 27/10/2026 | Ikalimony Helissa Melo da Silva | Adicionar a imagem de capa do EstudAe. | Orientações para adicionar a imagem na pasta res/drawable e utilizá-la na TelaInicial.kt. | Adicionamos a imagem de capa e corrigimos o nome do arquivo para capa_estudae.png. | Parcial | Verificar no Git |
| 27/10/2026 | Ikalimony Helissa Melo da Silva | Corrigir a TelaInicial.kt para evitar erros de compilação. | Revisão do código, correção de imports e substituição dos ícones por componentes mais simples. | Ajustamos o código da tela inicial para facilitar a compilação e integração com o projeto. | Parcial | Verificar no Git |
| 27/10/2026 | Ikalimony Helissa Melo da Silva | Criar uma tela de Rotinas funcional para o EstudAe. | Orientações e estrutura de código para implementar a tela de Rotinas de acordo com a organização do projeto. | Adaptamos a tela de Rotinas para funcionar com a estrutura existente do aplicativo. | Verificar | Verificar no Git |
| 27/10/2026 | Ana Beatriz | Atualizar o registro de uso de IA do projeto. | Organização das atividades realizadas, resultados obtidos e decisões tomadas durante o desenvolvimento. | Registramos as tarefas realizadas com auxílio de IA e mantivemos os commits para conferência. | Sim | Verificar no Git |
| 27/10/2026 | Ketsoanny | Conferir a integração da função de tarefas com a branch principal do EstudAe. | Orientações para verificar o histórico de commits, o estado do repositório e a integração do Pull Request. | Confirmamos que o commit a52bf4a, referente à integração da tela de tarefas ao Room, está no histórico e que o Pull Request nº 1 foi integrado à main. | Sim | a52bf4a e 6800b7d |
| 27/10/2026 | Ketsoanny | Verificar o estado atual do repositório Git e identificar alterações pendentes. | Orientações para utilizar git status, git log e git diff. | Confirmamos que a branch main está sincronizada com origin/main. Identificamos uma alteração local em .idea/misc.xml, que não foi incluída em um novo commit. | Sim | Não se aplica |
| 27/10/2026 | Ketsoanny | Conferir a estrutura dos arquivos Kotlin do aplicativo. | Orientações para listar os arquivos e identificar as entidades, os DAOs, as telas e a atividade principal. | Identificamos os arquivos de matérias, horários, tarefas, rotina, tela inicial e banco de dados. | Sim | Não se aplica |
| 27/10/2026 | Ketsoanny | Revisar a configuração do banco de dados Room. | Análise do arquivo AppDatabase.kt, incluindo as entidades registradas, os DAOs e as migrações entre as versões do banco. | Confirmamos a presença das entidades Materia, HorarioEstudo e Tarefa, além dos respectivos acessos aos DAOs. Identificamos a necessidade de verificar a compatibilidade das migrações com o histórico do banco. | Parcial | Não se aplica |
| 27/10/2026 | Ketsoanny | Revisar a entidade Tarefa.kt e o TarefaDao.kt. | Análise dos campos da entidade e das operações de inserção, consulta, atualização e exclusão. | Confirmamos que a estrutura contempla o título, a descrição, a data de entrega e o estado de conclusão das tarefas, além das operações necessárias para gerenciá-las. | Sim | a52bf4a |
| 27/10/2026 | Ketsoanny | Verificar a configuração do Retrofit no projeto. | Orientações para procurar interfaces de API, anotações de requisição e configuração da URL-base. | Confirmamos que as dependências do Retrofit e do conversor Gson estão declaradas no Gradle. A implementação e a utilização de uma interface de API ainda precisam ser confirmadas. | Parcial | Não se aplica |
| 27/10/2026 | Ketsoanny | Identificar os erros de compilação em MainActivity.kt e TelaInicial.kt. | Análise da captura do Android Studio, que apresentou quatro erros de compilação, incluindo três parâmetros inexistentes na chamada de TelaInicial(). | Identificamos uma incompatibilidade entre os parâmetros utilizados na chamada da tela inicial e sua implementação. Foi proposta a criação de uma tela inicial com botões para Matérias, Horários, Tarefas e Rotina. A correção ainda precisava ser aplicada e testada. | Não | Verificar no Git |
| 27/10/2026 | Ketsoanny | Criar uma interface inicial funcional para o EstudAe. | Proposta de código para TelaInicial.kt utilizando Jetpack Compose, com o nome do aplicativo, uma mensagem de boas-vindas e botões para acessar as funcionalidades. | A proposta foi apresentada para corrigir a incompatibilidade dos parâmetros e estruturar a tela inicial. A aplicação e a compilação do código ainda precisavam ser confirmadas. | Não | Verificar no Git |
| 27/10/2026 | Ketsoanny | Identificar as próximas etapas necessárias para a conclusão do EstudAe. | Checklist para conferir as funcionalidades de matérias, horários, tarefas, rotina, navegação, Retrofit e documentação. | Organizamos as próximas verificações para evitar duplicação de trabalho e identificar as pendências reais antes da entrega final. | Parcial | Não se aplica |
| 28/10/2026 | Larissa Vitoria da Silva | Corrigir e finalizar as telas de Rotina, Tarefas e Tela Inicial do EstudAe, revisar a organização dos pacotes e registrar o uso de IA. | Orientações para integrar a tela de Rotina ao HorarioEstudoDao, corrigir a implementação da TelaTarefas, remover a declaração indevida annotation class TelaTarefas, organizar os pacotes e implementar a TelaInicial. | Corrigimos e organizamos os arquivos do projeto, ajustamos a integração da tela de Rotina com o HorarioEstudoDao, corrigimos a utilização do TarefaDao na tela de Tarefas, removemos a declaração indevida annotation class TelaTarefas, implementamos a TelaInicial e registramos o uso de IA. | Sim | Verificar no Git |
| 27/11/2026 | Larissa Vitoria da Silva | Configurar a identidade visual do aplicativo EstudAe, incluindo nome, cores e ícone personalizado. | Orientações para configurar o nome no strings.xml, ajustar as cores no Color.kt, remover cores roxas de fábrica não utilizadas, conferir o tema no AndroidManifest.xml, criar o ícone pelo Image Asset Studio e salvar em loja/icone-512.png. | Personalizamos a identidade visual do aplicativo, ajustando o nome, as cores, o tema e o ícone. | Sim | Verificar no Git |
| 27/11/2026 | Larissa Vitoria da Silva | Adaptar a TelaTarefas.kt para mostrar os quatro estados e incluir o botão "Tentar novamente". | Orientações para implementar os estados de carregamento, sucesso, erro e lista vazia, além do botão para realizar uma nova tentativa. | Adaptamos a tela de tarefas para apresentar os quatro estados e incluímos o botão para tentar novamente. | Sim | Verificar no Git |
| 27/11/2026 | Ana Beatriz | Proteger a chave de assinatura do aplicativo. | Atualização do .gitignore para evitar o envio de arquivos de assinatura. | Reforçamos a segurança dos arquivos utilizados na assinatura do aplicativo. | Sim | 2928732 |
| 27/11/2026 | Ana Beatriz | Criar a estrutura de estados da interface. | Criação do arquivo UiState.kt com os estados Carregando, Vazio, Erro e Sucesso. | Organizamos os possíveis estados apresentados pela tela de matérias. | Sim | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Implementar o controle de estados no ViewModel. | Criação de MateriaViewModel.kt, utilizando StateFlow, try/catch e funções para carregar, inserir, excluir e tentar novamente. | O ViewModel passou a controlar os estados e tratar possíveis erros durante as operações com matérias. | Sim | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Integrar os estados ao MainActivity.kt. | Adaptação da interface para apresentar carregamento, lista vazia, sucesso e erro. | A tela de matérias passou a tratar os diferentes estados definidos pelo ViewModel. | Sim | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Organizar os textos da interface no strings.xml. | Inclusão dos textos utilizados nos estados e nas funcionalidades da tela. | Centralizamos as mensagens da interface nos recursos de strings do Android. | Sim | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Documentar os testes de sabotagem. | Criação do arquivo docs/sabotagem.md com cinco cenários de teste e seus resultados esperados. | Documentamos situações de lista vazia, carregamento, falha, nova tentativa e exclusão de matérias. | Parcial | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Compilar e verificar as alterações do P5. | Execução da compilação do projeto utilizando Gradle. | A compilação terminou com BUILD SUCCESSFUL. | Sim | 0e311b0 |
| 27/11/2026 | Ana Beatriz | Enviar as alterações para o GitHub. | Adição dos arquivos, commit e envio com git push para a branch docs/regras-ia-e-registro. | As alterações foram enviadas com sucesso para o repositório remoto. | Sim | 0e311b0 |
| 26/11/2026 | Ketsoanny | Localizar ou recriar a chave de assinatura .jks do EstudAe. | Orientações passo a passo para procurar arquivos .jks e .keystore, criar uma nova chave de assinatura e preencher os dados de identificação do certificado. | Localizei a pasta de chaves, configurei a identidade da assinatura e mantive a chave fora do repositório. | Sim | Não registrar a chave no Git; verificar no Git |
| 26/11/2026 | Ketsoanny | Configurar a geração do APK Release no Android Studio. | Orientações para ajustar a configuração de versão e assinatura e gerar o APK de lançamento. | Configurei a versão Release e gerei o arquivo app-release.apk. | Sim — compilação concluída | Verificar no Git |
| 26/11/2026 | Ketsoanny | Localizar o APK gerado e organizar os arquivos da entrega. | Instruções para localizar o APK nas pastas de saída do projeto e copiá-lo para a estrutura de entrega. | Localizei o APK Release e coloquei app-release.apk dentro de Entrega_EstudAe/01_APK. | Sim | Verificar no Git |
| 26/11/2026 | Ketsoanny | Registrar evidências da compilação bem-sucedida. | Orientações para identificar a mensagem BUILD SUCCESSFUL no Android Studio e salvar uma captura de tela como evidência. | Consegui registrar a evidência de compilação para a documentação da entrega. | Sim | Verificar no Git |
| 27/11/2026 | Ketsoanny | Conferir a assinatura digital do APK Release. | Orientações para localizar e utilizar o apksigner do Android SDK e consultar os dados do certificado do APK. | Verifiquei os dados do certificado e registrei os fingerprints SHA-256, SHA-1 e MD5 da assinatura Release. | Sim | Verificar no Git |
| 27/11/2026 | Ketsoanny | Comparar a assinatura do APK antigo com a assinatura do APK Release. | Explicações para comparar os certificados e interpretar os fingerprints apresentados pelo apksigner. | Identifiquei que o APK antigo estava assinado com certificado de debug e que o novo APK utiliza o certificado Release configurado para o projeto. | Sim | Não se aplica |
| 27/11/2026 | Ketsoanny | Proteger os arquivos sensíveis e revisar o .gitignore. | Orientações para ignorar arquivos .jks, .keystore e keystore.properties, além de revisar arquivos de configuração local. | Atualizei o .gitignore para evitar o envio da chave e de arquivos locais ao GitHub. | Sim | Alterações preparadas para commit; verificar no Git |
| 27/11/2026 | Ketsoanny | Organizar as evidências e a documentação da assinatura do APK. | Sugestões para organizar a pasta de entrega e documentar as informações da assinatura Release. | Organizei as evidências em 03_EVIDENCIAS e a documentação em 04_DOCUMENTACAO, incluindo assinatura-apk-release.png e evidencia-assinatura-apk.md. | Sim | Verificar no Git |
| 27/11/2026 | Ketsoanny | Conferir as alterações pendentes antes de enviar ao GitHub. | Explicações sobre git status, arquivos modificados, arquivos não rastreados e preparação de alterações para commit. | Revisei o estado do repositório e identifiquei os arquivos que ainda precisavam ser adicionados ou tratados antes do envio. | Sim | Verificar no Git |
| 27/11/2026 | Ketsoanny | Enviar as alterações do projeto para o GitHub. | Orientações para preparar o commit e executar git push na branch principal. | Enviei as alterações para o repositório remoto e confirmei a sincronização da branch main. | Sim | Verificar no Git |
| 30/11/2026 | Ketsoanny | Organizar a divisão das atividades de conferência do projeto entre quatro integrantes. | Sugestão de divisão das tarefas para revisar o projeto conforme o manual, considerando a equipe atual. | Ajustei a divisão para quatro pessoas e corrigi a composição da equipe, considerando Larissa Vitoria no lugar de Estefani. | Não se aplica | Não se aplica |
| 30/11/2026 | Ketsoanny | Revisar o registro de uso de IA para incluir as atividades realizadas durante a preparação da entrega. | Apoio para identificar, organizar e descrever as solicitações feitas à IA, os resultados obtidos e as ações realizadas pela equipe. | Ampliei o registro com as atividades de configuração do Release, assinatura, geração e organização do APK, evidências, documentação, Git e organização da revisão final. | Em revisão | Não se aplica |
| 30/11/2026 | Ketsoanny | Utilizar o Claude para revisar o projeto inteiro e conferir o código, as branches e a documentação com os requisitos do Manual do Projeto Final. | Análise geral do projeto, com identificação de itens concluídos, pendências, problemas e sugestões de correção. | Utilizamos a análise para identificar tarefas pendentes, organizar as correções e planejar as atividades necessárias para a entrega de 10/12. | Parcial — revisão realizada; correções pendentes. | Não se aplica |
| 30/11/2026 | Ketsoanny | Organizar as pendências identificadas na revisão do projeto em uma checklist Markdown. | Checklist dividida em Git, código, documentação, testes, pasta da loja e entrega final. | Organizamos as atividades por etapas e sugerimos uma divisão de responsabilidades entre as integrantes. | Não se aplica | Não se aplica |

## 4. O que aprendemos

Durante o desenvolvimento do EstudAê, a equipe utilizou ferramentas de Inteligência Artificial para auxiliar na programação, na documentação, na organização do projeto e na identificação de erros. Entretanto, foi necessário revisar as respostas, adaptar sugestões e testar as alterações para garantir que funcionassem na estrutura real do aplicativo.

### O que a IA fez bem

- Ajudou a explicar códigos e conceitos que ainda não conhecíamos.
- Auxiliou na identificação de erros de programação e configuração.
- Sugeriu formas de organizar arquivos, pacotes e componentes.
- Ajudou a estruturar documentos, requisitos e registros do projeto.
- Orientou a utilização do Git e do GitHub.
- Ajudou a organizar as etapas de compilação e preparação da entrega.

### Sugestões que precisaram ser corrigidas ou rejeitadas

- Algumas sugestões de código não correspondiam aos parâmetros e às classes existentes no projeto.
- Algumas orientações consideravam ferramentas ou estruturas que não eram utilizadas pela equipe.
- Foi necessário adaptar códigos para manter a compatibilidade com Room, Jetpack Compose e a organização já existente.
- Algumas respostas precisaram ser conferidas antes de serem aplicadas, pois uma sugestão da IA não significa que a funcionalidade esteja concluída.
- A equipe precisou verificar os testes e a compilação antes de considerar uma alteração pronta.

### O que cada integrante aprendeu

**Larissa Vitoria da Silva — Telas, Jetpack Compose e navegação**

Durante o desenvolvimento do EstudAê, aprendi a criar e organizar telas utilizando Jetpack Compose e Material 3, além de estruturar a navegação entre as diferentes partes do aplicativo. Também aprendi a integrar as telas ao MainActivity, padronizar a identidade visual e organizar os componentes da interface.

Aprendi a trabalhar com o Android Studio, identificar e corrigir erros, acompanhar alterações pelo Git e GitHub e colaborar com a equipe por meio de branches e commits. Também desenvolvi mais autonomia para analisar sugestões da IA, adaptar os códigos à necessidade do projeto e testar as alterações antes de considerá-las concluídas.

**Ana Beatriz — Banco de dados e gerenciamento de matérias**

Durante o desenvolvimento do EstudAê, aprendi a trabalhar com Room, criar entidades e DAOs e realizar operações de inserção, consulta, atualização e exclusão de dados. Também desenvolvi conhecimentos sobre ViewModel, StateFlow e organização dos estados da interface.

Aprendi a integrar o banco de dados com a interface, tratar diferentes situações da aplicação e verificar a compilação das alterações. Também compreendi a importância de proteger arquivos sensíveis e registrar as alterações realizadas no GitHub.

**Ketsoanny — Organização, documentação e preparação da entrega**

Durante o desenvolvimento do EstudAê, aprendi a organizar a documentação do projeto, elaborar requisitos, revisar o README e manter o registro de uso de Inteligência Artificial atualizado. Também desenvolvi conhecimentos sobre Git e GitHub, branches, commits e integração das alterações.

Aprendi a preparar a versão de lançamento, gerar o APK Release, verificar a assinatura digital e organizar as evidências da entrega. Além disso, compreendi a importância de comparar o projeto com os requisitos do manual e conferir cada pendência antes da finalização.

**Ikalimony Helissa Melo da Silva — Tarefas, horários e testes**

Durante o desenvolvimento do EstudAê, aprendi a desenvolver e adaptar telas em Kotlin para as funcionalidades de tarefas e horários. Também aprendi a organizar componentes da interface e ajustar códigos para integrá-los à estrutura existente do aplicativo.

Desenvolvi conhecimentos sobre testes, identificação de problemas e verificação do funcionamento das telas. Também compreendi a importância de adaptar as sugestões da IA e conferir se as funcionalidades realmente atendem às necessidades do projeto.

### Atividades que conseguimos realizar com mais autonomia

- **Larissa:** organizar telas, ajustar componentes visuais, trabalhar com navegação e acompanhar alterações no Git.
- **Ana Beatriz:** trabalhar com entidades, DAOs, Room e estados da interface.
- **Ketsoanny:** organizar documentação, conferir commits, preparar a versão de entrega e revisar pendências.
- **Ikalimony:** desenvolver e adaptar telas, organizar funcionalidades de tarefas e horários e realizar testes.

Essas habilidades foram desenvolvidas durante o projeto. A equipe reconhece que ainda pode precisar consultar documentações e buscar ajuda para resolver problemas mais complexos.

## 5. Mudança pequena feita sem IA (treino para 10/12)

Cada integrante deverá realizar uma pequena alteração no aplicativo sem utilizar ferramentas de Inteligência Artificial, registrando o que foi modificado.

| Integrante | O que mudou no app | Data |
|---|---|---|
| Larissa Vitoria da Silva | Preencher após realizar a alteração sem IA. | |
| Ana Beatriz | Preencher após realizar a alteração sem IA. | |
| Ketsoanny | Preencher após realizar a alteração sem IA. | |
| Ikalimony | Preencher após realizar a alteração sem IA. | |

## 6. Observações finais

- Os registros devem corresponder às atividades realmente realizadas.
- Os commits devem ser conferidos diretamente no GitHub.
- Atividades ainda não testadas devem permanecer identificadas como pendentes.
- As sugestões geradas pela IA não significam que a implementação foi concluída.
- Cada integrante é responsável por compreender e explicar as alterações realizadas em sua parte do projeto.
- O uso de Inteligência Artificial deve ser transparente e registrado.
- A equipe deve conseguir explicar o funcionamento do aplicativo e as decisões tomadas durante o desenvolvimento.
- Este documento deverá ser atualizado até a entrega final do EstudAê.
