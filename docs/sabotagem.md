# Relatório de Testes de Sabotagem

**Projeto:** EstudAe  
**Data dos testes:** 30/11/2026

## Objetivo

Verificar o comportamento do aplicativo em situações inesperadas, garantindo que os erros sejam tratados corretamente e que o aplicativo continue funcionando.

## 1. Teste de instalação

**Procedimento:** O aplicativo foi desinstalado e instalado novamente no dispositivo.

**Resultado:** O aplicativo foi instalado com sucesso e as telas funcionaram normalmente.

**Status:** Aprovado.

**Evidência:** `sabotagem/01-instalacao.png`

## 2. Teste de carregamento

**Procedimento:** Foi adicionada uma espera de 2 segundos (`delay(2000)`) para simular um carregamento mais demorado.

**Resultado:** O aplicativo carregou normalmente e continuou funcionando.

**Status:** Aprovado.

**Evidência:** `sabotagem/02-carregamento.png`

## 3. Teste de campos obrigatórios

**Procedimento:** Foi realizada uma tentativa de cadastro sem preencher as informações obrigatórias.

**Resultado:** O aplicativo não permitiu salvar o cadastro. O botão permaneceu desabilitado.

**Status:** Aprovado.

**Evidência:** `sabotagem/03-campos-obrigatorios.png`

## 4. Teste de erro no carregamento

**Procedimento:** Foi inserida uma exceção proposital durante o carregamento para simular uma falha.

**Resultado:** O aplicativo não fechou e apresentou a opção de tentar novamente. Após a retirada do código de teste, a funcionalidade voltou a operar normalmente.

**Status:** Aprovado.

**Evidência:** `sabotagem/04-erro-carregamento.png`

## 5. Teste sem conexão com a internet

**Procedimento:** O aplicativo foi utilizado sem conexão com a internet.

**Resultado:** As funcionalidades testadas continuaram funcionando normalmente.

**Status:** Aprovado.

**Evidência:** `sabotagem/05-sem-internet.png`

## 6. Teste de erro ao salvar tarefa

**Procedimento:** Foi inserida uma exceção proposital durante a operação de salvamento de uma tarefa.

**Resultado inicial:** O aplicativo fechou durante o primeiro teste.

**Correção:** O tratamento de erros da tela de tarefas foi corrigido.

**Novo teste:** Após a correção, o aplicativo não fechou e apresentou uma mensagem de erro ao usuário.

**Status:** Aprovado após correção.

**Evidência:** `sabotagem/06-erro-salvamento.png`

## Conclusão

Os testes permitiram identificar e corrigir uma falha no tratamento de erros durante o salvamento de tarefas. Após a correção, o aplicativo apresentou o comportamento esperado nos testes realizados.