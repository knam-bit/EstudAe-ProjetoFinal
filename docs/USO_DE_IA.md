Registro de Uso de IA --- EstudAê
Este registro é obrigatório. Cada vez que a equipe usar IA de forma
relevante, anote uma linha na tabela.

As regras gerais estão em \(AGENTS.md\)(../AGENTS.md).
Ferramentas usadas
  Ferramenta             Para quê
  Gemini (Android Studio Ajuda na escrita e organização do código
/ Agent Mode)          

  ChatGPT                Auxílio na criação, organização, explicação e
correção de código do aplicativo
Claude                 Ferramenta disponível para auxiliar no
desenvolvimento, quando utilizada
Como a equipe usa a IA
- A IA ajuda a escrever código, mas a equipe revisa, testa no
  celular e entende tudo antes de aceitar.
- Pedimos tarefas pequenas, uma por vez.
- Cada bloco aceito vira um commit próprio.
- Nenhuma chave ou senha é enviada para a IA (ver .aiexclude).
Registro de uso de Inteligência Artificial --- EstudAe
  Data         Integrante   O que pedimos à IA   O que a IA gerou                  O que aceitamos / mudamos         Testado?     Commit
  07/10/2026   Ketsoanny    Auxiliar na          Apoio na organização dos          Elaborei e organizei o documento  Não se       Não se
elaboração do PRD do requisitos e objetivos do         conforme a proposta do projeto.   aplica       aplica
EstudAe.             aplicativo.                                                                      

  07/10/2026   Ketsoanny    Auxiliar na          Apoio na estruturação das         Organizei o Canvas conforme a     Não se       Não se
elaboração do Canvas informações e do planejamento.    proposta do EstudAe.              aplica       aplica
do projeto.                                                                                           

  07/10/2026   Ketsoanny    Auxiliar na          Sugestões de estrutura e          Elaborei e ajustei a documentação Não se       Não se
elaboração do        descrição do aplicativo.          do projeto.                       aplica       aplica
README.                                                                                               

  07/10/2026   Ketsoanny    Auxiliar na criação  Apoio na organização das          Organizei o arquivo conforme as   Não se       Não se
do AGENTS.md.        instruções do projeto.            necessidades do repositório.      aplica       aplica

  07/10/2026   Ketsoanny    Criar o projeto no   Orientações para configuração e   Criei o projeto e iniciei sua     Sim          Verificar no
Android Studio.      organização inicial.              estrutura no Android Studio.                   Git

  07/10/2026   Ketsoanny    Organizar os pacotes Orientações para estruturar os    Iniciei a organização, mas parte  Parcial      Verificar no
e a estrutura        componentes do projeto.           do boilerplate permaneceu                      Git
inicial do                                             pendente.
aplicativo.                                                                                           

  07/10/2026   Ketsoanny    Planejar a entidade  Apoio na definição da estrutura   Desenvolvi a entidade, mas        Verificar    Verificar no
de tarefas e         de dados.                         preciso confirmar o commit                     Git
horários.                                              correspondente.                                

  21/10/2026   Ketsoanny    Configurar Room,     Orientações e trechos de código   A configuração do boilerplate não Parcial      Verificar no
Retrofit,            para configurar a arquitetura.    foi totalmente concluída.                      Git
Navigation,
NavTarget e os
pacotes do projeto.                                                                                   

  21/10/2026   IKALIMONY    Criar a tela de      Estrutura da interface em Kotlin  Desenvolvi e adaptei a tela de    Verificar    Verificar no
HELISSA MELO tarefas e horários.  para organizar tarefas e          tarefas à estrutura do EstudAe.                Git
DA SILVA                          horários.                                                                        

  21/10/2026   Ketsoanny    Criar ou ajustar a   Estrutura de dados para           Desenvolvi a entidade, mas        Verificar    Verificar no
entidade de tarefas  representar tarefas e horários.   preciso confirmar se foi                       Git
e horários.                                            registrada em um commit.                       

  21/10/2026   IKALIMONY    Testar o aplicativo  Orientações para verificar o      Fui responsável por testar o      Sim          Verificar no
HELISSA MELO EstudAe.             funcionamento das telas e         aplicativo, verificar seu                      Git
DA SILVA                          identificar possíveis erros.      funcionamento e identificar
possíveis problemas.                           

  21/10/2026   Ana Beatriz  Criar a entidade     Classe Materia.kt com ID, nome, Aceitamos a estrutura da entidade Sim          Verificar no
Materia com Room.  professor e descrição.            para armazenar as matérias.                    Git

  21/10/2026   Ana Beatriz  Criar o DAO para     Classe MateriaDao.kt com        Utilizamos as operações           Sim          Verificar no
gerenciar as         operações para inserir,           necessárias para gerenciar as                  Git
matérias.            consultar, atualizar e excluir    matérias no banco de dados.
matérias.                                                                        

  21/10/2026   Ana Beatriz  Configurar o banco   Classe AppDatabase.kt e         Mantivemos a configuração         Sim          Verificar no
de dados Room.       configuração das dependências no  compatível com a estrutura do                  Git
Gradle.                           aplicativo.                                    

  21/10/2026   Ana Beatriz  Criar e integrar a   Tela TelaMaterias.kt integrada  Adaptamos a tela à estrutura      Sim          f659125
tela de matérias.    ao MainActivity.kt.             existente do aplicativo.                       

  21/10/2026   Larissa      Criar a tela inicial Arquivo TelaInicial.kt com a    Criamos um arquivo separado para  Verificar    Verificar no
Vitoria da   do EstudAe.          interface inicial do aplicativo.  organizar a tela inicial.                      Git
Silva                                                                                                              

  21/10/2026   Larissa      Organizar o          Código para inicializar o         Adaptamos a atividade principal   Verificar    Verificar no
Vitoria da   MainActivity.kt.   aplicativo e organizar a exibição para integrar as telas.                        Git
Silva                             das telas.                                                                       

  21/10/2026   Larissa      Separar as telas do  Arquivos TelaRotina.kt e        Organizamos as telas              Verificar    Verificar no
Vitoria da   aplicativo em        TelaTarefas.kt.                 separadamente para facilitar a                 Git
Silva        arquivos Kotlin.                                       manutenção.                                    

  21/10/2026   Larissa      Implementar a        Estrutura de navegação entre      Adaptamos a navegação à           Verificar    Verificar no
Vitoria da   navegação entre as   Matérias, Rotina e Tarefas.       organização do projeto.                        Git
Silva        telas.                                                                                                

  21/10/2026   Larissa      Organizar e enviar   Orientações e comandos Git para   Preparamos e enviamos alterações  Verificar    Verificar no
Vitoria da   as alterações do     adicionar arquivos, criar commits ao repositório remoto.                         Git
Silva        Android Studio para  e sincronizar a branch main.
o GitHub.                                                                                             

  22/10/2026   Larissa      Verificar o estado   Orientações para conferir o Git,  Sincronizamos as alterações com o Parcial      25303ad
Vitoria da   das alterações e     atualizar as alterações remotas e repositório remoto e confirmamos
Silva        sincronizar o        enviar os commits.                o envio pelo terminal.
projeto com o
GitHub.                                                                                               

  22/10/2026   Larissa      Revisar a            Orientações para verificar        Identificamos a necessidade de    Pendente     Verificar no
Vitoria da   organização das      MainActivity.kt,                confirmar se as telas de rotina e              Git
Silva        telas e a navegação  TelaInicial.kt, TelaRotina.kt tarefas estão implementadas e se
do EstudAe.          e TelaTarefas.kt.               os arquivos duplicados foram
removidos.                                     

  22/10/2026   Larissa      Atualizar o registro Sugestões para documentar as      Organizamos os registros das      Parcial      Verificar no
Vitoria da   de uso de IA do      atividades realizadas, os         atividades e identificamos o que               Git
Silva        projeto.             resultados e os testes pendentes. ainda precisa ser validado.                    

  27/10/2026   Ana Beatriz  Implementar a edição Inclusão da opção de editar uma   Integramos a atualização dos      Sim          d18e693
de matérias.         matéria, alterar os campos e      dados ao DAO e à tela de
salvar as modificações.           matérias.                                      

  27/10/2026   Ana Beatriz  Integrar a           Encaminhamento da função de       Adaptamos a atividade principal   Sim          d18e693
atualização de       atualização para o DAO utilizando para permitir a atualização das
matérias ao          lifecycleScope e corrotinas.    matérias no banco de dados.
MainActivity.kt.                                                                                    

  27/10/2026   Ana Beatriz  Resolver conflito de Orientações para revisar o        Mantivemos a integração das telas Parcial      Rebase em
integração entre as  conflito no MainActivity.kt     de Matérias, Rotina e Tarefas e a              andamento;
alterações locais e  durante o rebase da branch        função de atualização de                       confirmar no
as atualizações do   main.                           matérias.                                      Git
GitHub.                                                                                               

  27/10/2026   IKALIMONY    Criar e organizar a  Auxílio na criação da             Desenvolvemos e organizamos a     Parcial      Verificar no
HELISSA MELO tela inicial do      TelaInicial.kt com imagem de    interface inicial conforme a                   Git
DA SILVA     EstudAe.             capa, mensagem de boas-vindas e   estrutura do projeto.
opções para Matérias, Horários,
Tarefas e Rotina.                                                                

  27/10/2026   IKALIMONY    Adicionar a imagem   Orientações para adicionar a      Adicionamos a imagem de capa e    Parcial      Verificar no
HELISSA MELO de capa do EstudAe.  imagem na pasta res/drawable e  corrigimos o nome do arquivo para              Git
DA SILVA                          utilizá-la na TelaInicial.kt.   capa_estudae.png.                            

  27/10/2026   IKALIMONY    Corrigir a           Revisão do código, correção de    Ajustamos o código da tela        Parcial      Verificar no
HELISSA MELO TelaInicial.kt     imports e substituição dos ícones inicial para facilitar a                       Git
DA SILVA     para evitar erros de por componentes mais simples.     compilação e integração com o
compilação.                                            projeto.                                       

  27/10/2026   IKALIMONY    Criar uma tela de    Orientações e estrutura de código Adaptamos a tela de Rotinas para  Verificar    Verificar no
HELISSA MELO Rotinas funcional    para implementar a tela de        funcionar com a estrutura                      Git
DA SILVA     para o EstudAe.      Rotinas de acordo com a           existente do aplicativo.
organização do projeto.                                                          

  27/10/2026   Ana Beatriz  Atualizar o registro Organização das atividades        Registramos as tarefas realizadas Sim          Verificar no
de uso de IA do      realizadas, resultados obtidos e  com auxílio de IA e mantivemos os              Git
projeto.             decisões tomadas durante o        commits para conferência.
desenvolvimento.                                                                 

  27/10/2026   Ketsoanny    Conferir a           Orientações para verificar o      Confirmamos que o commit          Sim          a52bf4a e
integração da função histórico de commits, o estado do a52bf4a, referente à integração              6800b7d
de tarefas com a     repositório e a integração do     da tela de tarefas ao Room, está
branch principal do  Pull Request.                     no histórico e que o Pull Request
EstudAe.                                               nº 1 foi integrado à main.                   

  27/10/2026   Ketsoanny    Verificar o estado   Orientações para utilizar         Confirmamos que a branch main   Sim          Não se
atual do repositório git status, git log e         está sincronizada com                          aplica
Git e identificar    git diff.                       origin/main. Identificamos uma
alterações                                             alteração local em
pendentes.                                             .idea/misc.xml, que não foi
incluída em um novo commit.                    

  27/10/2026   Ketsoanny    Conferir a estrutura Orientações para listar os        Identificamos os arquivos de      Sim          Não se
dos arquivos Kotlin  arquivos e identificar as         matérias, horários, tarefas,                   aplica
do aplicativo.       entidades, os DAOs, as telas e a  rotina, tela inicial e banco de
atividade principal.              dados.                                         

  27/10/2026   Ketsoanny    Revisar a            Análise do arquivo                Confirmamos a presença das        Parcial      Não se
configuração do      AppDatabase.kt, incluindo as    entidades Materia,                           aplica
banco de dados Room. entidades registradas, os DAOs e  HorarioEstudo e Tarefa, além
as migrações entre as versões do  dos respectivos acessos aos DAOs.
banco.                            Identificamos a necessidade de
verificar a compatibilidade das
migrações com o histórico do
banco.                                         

  27/10/2026   Ketsoanny    Revisar a entidade   Análise dos campos da entidade e  Confirmamos que a estrutura       Sim          a52bf4a
Tarefa.kt e o      das operações de inserção,        contempla o título, a descrição,
TarefaDao.kt.      consulta, atualização e exclusão. a data de entrega e o estado de
conclusão das tarefas, além das
operações necessárias para
gerenciá-las.                                  

  27/10/2026   Ketsoanny    Verificar a          Orientações para procurar         Confirmamos que as dependências   Parcial      Não se
configuração do      interfaces de API, anotações de   do Retrofit e do conversor Gson                aplica
Retrofit no projeto. requisição e configuração da      estão declaradas no Gradle. A
URL-base.                         implementação e a utilização de
uma interface de API ainda
precisam ser confirmadas.                      

  27/10/2026   Ketsoanny    Identificar os erros Análise da captura do Android     Identificamos uma                 Não          Verificar no
de compilação em     Studio, que apresentou quatro     incompatibilidade entre os                     Git
MainActivity.kt e  erros de compilação, incluindo    parâmetros utilizados na chamada
TelaInicial.kt.    três parâmetros inexistentes na   da tela inicial e sua
chamada de TelaInicial().       implementação. Foi proposta a
criação de uma tela inicial com
botões para Matérias, Horários,
Tarefas e Rotina. A correção
ainda precisava ser aplicada e
testada.                                       

  27/10/2026   Ketsoanny    Criar uma interface  Proposta de código para           A proposta foi apresentada para   Não          Verificar no
inicial funcional    TelaInicial.kt utilizando       corrigir a incompatibilidade dos               Git
para o EstudAe.      Jetpack Compose, com o nome do    parâmetros e estruturar a tela
aplicativo, uma mensagem de       inicial. A aplicação e a
boas-vindas e botões para acessar compilação do código ainda
as funcionalidades.               precisavam ser confirmadas.                    

  27/10/2026   Ketsoanny    Identificar as       Checklist para conferir as        Organizamos as próximas           Parcial      Não se
próximas etapas      funcionalidades de matérias,      verificações para evitar                       aplica
necessárias para a   horários, tarefas, rotina,        duplicação de trabalho e
conclusão do         navegação, Retrofit e             identificar as pendências reais
EstudAe.             documentação.                     antes da entrega final.                        

  28/10/2026   Larissa      Corrigir e finalizar Orientações para integrar a tela  Corrigimos e organizamos os       Sim          Verificar no
Vitoria da   as telas de Rotina,  de Rotina ao HorarioEstudoDao,  arquivos do projeto, ajustamos a               Git
Silva        Tarefas e Tela       corrigir a implementação da       integração da tela de Rotina com
Inicial do EstudAe,  TelaTarefas, remover a          o HorarioEstudoDao, corrigimos
revisar a            declaração indevida               a utilização do TarefaDao na
organização dos      annotation class TelaTarefas,   tela de Tarefas, removemos a
pacotes e registrar  organizar os pacotes e            declaração indevida
o uso de IA.         implementar a TelaInicial.      annotation class TelaTarefas,
implementamos a TelaInicial e
registramos o uso de IA.                       

  27/11/2026   Larissa      Configurar a         Orientações para configurar o     Personalizamos a identidade       Sim          Verificar no
Vitoria da   identidade visual do nome no strings.xml, ajustar as visual do aplicativo, ajustando o              Git
Silva        aplicativo EstudAe,  cores no Color.kt, remover      nome, as cores, o tema e o ícone.
incluindo nome,      cores roxas de fábrica não
cores e ícone        utilizadas, conferir o tema no
personalizado.       AndroidManifest.xml, criar o
ícone pelo Image Asset Studio e
salvar em loja/icone-512.png.                                                  

  27/11/2026   Larissa      Adaptar a            Orientações para implementar os   Adaptamos a tela de tarefas para  Sim          Verificar no
Vitoria da   TelaTarefas.kt     estados de carregamento, sucesso, apresentar os quatro estados e                 Git
Silva        para mostrar os      erro e lista vazia, além do botão incluímos o botão para tentar
quatro estados e     para realizar uma nova tentativa. novamente.
incluir o botão
"Tentar novamente".                                                                                   

  27/11/2026   Ana Beatriz  Proteger a chave de  Atualização do .gitignore para  Reforçamos a segurança dos        Sim          2928732
assinatura do        evitar o envio de arquivos de     arquivos utilizados na assinatura
aplicativo.          assinatura.                       do aplicativo.                                 

  27/11/2026   Ana Beatriz  Criar a estrutura de Criação do arquivo UiState.kt   Organizamos os possíveis estados  Sim          0e311b0
estados da           com os estados Carregando,      apresentados pela tela de
interface.           Vazio, Erro e Sucesso.      matérias.                                      

  27/11/2026   Ana Beatriz  Implementar o        Criação de MateriaViewModel.kt, O ViewModel passou a controlar os Sim          0e311b0
controle de estados  utilizando StateFlow,           estados e tratar possíveis erros
no ViewModel.        try/catch e funções para        durante as operações com
carregar, inserir, excluir e      matérias.
tentar novamente.                                                                

  27/11/2026   Ana Beatriz  Integrar os estados  Adaptação da interface para       A tela de matérias passou a       Sim          0e311b0
ao                   apresentar carregamento, lista    tratar os diferentes estados
MainActivity.kt.   vazia, sucesso e erro.            definidos pelo ViewModel.                      

  27/11/2026   Ana Beatriz  Organizar os textos  Inclusão dos textos utilizados    Centralizamos as mensagens da     Sim          0e311b0
da interface no      nos estados e nas funcionalidades interface nos recursos de strings
strings.xml.       da tela.                          do Android.                                    

  27/11/2026   Ana Beatriz  Documentar os testes Criação do arquivo                Documentamos situações de lista   Parcial      0e311b0
de sabotagem.        docs/sabotagem.md com cinco     vazia, carregamento, falha, nova
cenários de teste e seus          tentativa e exclusão de matérias.
resultados esperados.                                                            

  27/11/2026   Ana Beatriz  Compilar e verificar Execução da compilação do projeto A compilação terminou com         Sim          0e311b0
as alterações do P5. utilizando Gradle.                BUILD SUCCESSFUL.                            

  27/11/2026   Ana Beatriz  Enviar as alterações Adição dos arquivos, commit e     As alterações foram enviadas com  Sim          0e311b0
para o GitHub.       envio com git push para a       sucesso para o repositório
branch                            remoto.
docs/regras-ia-e-registro.                                                     

  26/11/2026   Ketsoanny    Localizar ou recriar Orientações passo a passo para    Localizei a pasta de chaves,      Sim          Não
a chave de           procurar arquivos .jks e        configurei a identidade da                     registrar a
assinatura .jks do .keystore, criar uma nova chave assinatura e mantive a chave fora              chave no
EstudAe.             de assinatura e preencher os      do repositório.                                Git;
dados de identificação do                                                        verificar no
certificado.                                                                     Git

  26/11/2026   Ketsoanny    Configurar a geração Orientações para ajustar a        Configurei a versão Release e     Sim ---      Verificar no
do APK Release no    configuração de versão e          gerei o arquivo                   compilação   Git
Android Studio.      assinatura e gerar o APK de       app-release.apk.                concluída
lançamento.                                                                      

  26/11/2026   Ketsoanny    Localizar o APK      Instruções para localizar o APK   Localizei o APK Release e         Sim          Verificar no
gerado e organizar   nas pastas de saída do projeto e  coloquei app-release.apk dentro              Git
os arquivos da       copiá-lo para a estrutura de      de Entrega_EstudAe/01_APK.
entrega.             entrega.                                                                         

  26/11/2026   Ketsoanny    Registrar evidências Orientações para identificar a    Consegui registrar a evidência de Sim          Verificar no
da compilação        mensagem BUILD SUCCESSFUL no    compilação para a documentação da              Git
bem-sucedida.        Android Studio e salvar uma       entrega.
captura de tela como evidência.                                                  

  27/11/2026   Ketsoanny    Conferir a           Orientações para localizar e      Verifiquei os dados do            Sim          Verificar no
assinatura digital   utilizar o apksigner do Android certificado e registrei os                     Git
do APK Release.      SDK e consultar os dados do       fingerprints SHA-256, SHA-1 e MD5
certificado do APK.               da assinatura Release.                         

  27/11/2026   Ketsoanny    Comparar a           Explicações para comparar os      Identifiquei que o APK antigo     Sim          Não se
assinatura do APK    certificados e interpretar os     estava assinado com certificado                aplica
antigo com a         fingerprints apresentados pelo    de debug e que o novo APK utiliza
assinatura do APK    apksigner.                      o certificado Release configurado
Release.                                               para o projeto.                                

  27/11/2026   Ketsoanny    Proteger os arquivos Orientações para ignorar arquivos Atualizei o .gitignore para     Sim          Alterações
sensíveis e revisar  .jks, .keystore e             evitar o envio da chave e de                   preparadas
o .gitignore.      keystore.properties, além de    arquivos locais ao GitHub.                     para commit;
revisar arquivos de configuração                                                 verificar no
local.                                                                           Git

  27/11/2026   Ketsoanny    Organizar as         Sugestões para organizar a pasta  Organizei as evidências em        Sim          Verificar no
evidências e a       de entrega e documentar as        03_EVIDENCIAS e a documentação               Git
documentação da      informações da assinatura         em 04_DOCUMENTACAO, incluindo
assinatura do APK.   Release.                          assinatura-apk-release.png e
evidencia-assinatura-apk.md.                 

  27/11/2026   Ketsoanny    Conferir as          Explicações sobre git status,   Revisei o estado do repositório e Sim          Verificar no
alterações pendentes arquivos modificados, arquivos    identifiquei os arquivos que                   Git
antes de enviar ao   não rastreados e preparação de    ainda precisavam ser adicionados
GitHub.              alterações para commit.           ou tratados antes do envio.                    

  27/11/2026   Ketsoanny    Enviar as alterações Orientações para preparar o       Enviei as alterações para o       Sim          Verificar no
do projeto para o    commit e executar git push na   repositório remoto e confirmei a               Git
GitHub.              branch principal.                 sincronização da branch main.                

  30/11/2026   Ketsoanny    Organizar a divisão  Sugestão de divisão das tarefas   Ajustei a divisão para quatro     Não se       Não se
das atividades de    para revisar o projeto conforme o pessoas e corrigi a composição da aplica       aplica
conferência do       manual, considerando a equipe     equipe, considerando Larissa
projeto entre quatro atual.                            Vitoria no lugar de Estefani.
integrantes.                                                                                          
30/11/2026   Ketsoanny    Revisar o registro   Apoio para identificar, organizar Ampliei o registro com as         Em revisão   Não se
de uso de IA para    e descrever as solicitações       atividades de configuração do                  aplica
incluir as           feitas à IA, os resultados        Release, assinatura, geração e
atividades           obtidos e as ações realizadas     organização do APK, evidências,
realizadas durante a pela equipe.                      documentação, Git e organização
preparação da                                          da revisão final.
entrega.
O que aprendemos
Preencham ao final (M6): o que a IA fez bem, onde errou, o que cada
integrante aprendeu e conseguiria fazer sozinho.
Mudança pequena feita sem IA (treino para 10/12)
  Integrante    O que mudou no app   Data
  Larissa
Ana Beatriz
Ketsoanny
ikalimony
