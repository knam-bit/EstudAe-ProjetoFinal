# Guia de Git e GitHub — EstudAe

## 1. Objetivo

Este documento apresenta os procedimentos utilizados pela equipe EstudAe para organizar o código-fonte, controlar versões e compartilhar alterações por meio do Git e GitHub.

## 2. Clonar o repositório

Para baixar o projeto pela primeira vez, abra o terminal e execute:

```bash
git clone https://github.com/knam-bit/EstudAe-ProjetoFinal.git
```

Depois, entre na pasta do projeto:

```bash
cd EstudAe-ProjetoFinal
```

## 3. Verificar a situação do Git

Antes de começar a trabalhar, execute:

```bash
git status
```

Esse comando mostra os arquivos modificados, adicionados e ainda não rastreados.

## 4. Atualizar a branch principal

Antes de criar uma nova branch, atualize a versão local:

```bash
git checkout main
git pull origin main
```

## 5. Criar uma branch

Cada integrante deve criar uma branch para trabalhar em suas tarefas, evitando fazer alterações diretamente na `main`.

Padrão utilizado:

```text
feature/nome-da-funcionalidade
docs/nome-da-documentacao
fix/nome-da-correcao
```

Exemplo:

```bash
git checkout -b docs/revisao-documentacao
```

## 6. Adicionar alterações

Depois de realizar as alterações, adicione os arquivos:

```bash
git add .
```

Confira o que será enviado:

```bash
git status
```

## 7. Criar um commit

Os commits devem apresentar mensagens curtas e objetivas.

Padrões:

- `feat:` para novas funcionalidades.
- `fix:` para correções.
- `docs:` para alterações na documentação.
- `chore:` para tarefas de organização.

Exemplos:

```bash
git commit -m "docs: atualiza guia do GitHub"
git commit -m "feat: adiciona tela inicial"
git commit -m "fix: corrige navegacao entre telas"
```

## 8. Enviar alterações para o GitHub

Envie sua branch:

```bash
git push -u origin nome-da-branch
```

Exemplo:

```bash
git push -u origin docs/revisao-documentacao
```

## 9. Criar um Pull Request

Depois de enviar a branch:

1. Acesse o repositório no GitHub.
2. Clique em **Compare & pull request**, quando disponível.
3. Confira se a branch de destino é `main`.
4. Escreva um título e uma descrição das alterações.
5. Revise os arquivos modificados.
6. Solicite a revisão de um integrante da equipe.
7. Aguarde a aprovação antes de integrar à `main`.

## 10. Cuidados importantes

- Não trabalhar diretamente na `main`.
- Atualizar a branch antes de começar uma tarefa.
- Não enviar arquivos desnecessários.
- Não alterar o banco de dados sem autorização do responsável.
- Conferir os arquivos antes de fazer commit.
- Utilizar mensagens de commit padronizadas.
- Testar as alterações antes de abrir um Pull Request.
- Comunicar conflitos e alterações importantes à equipe.

## 11. Resolução de conflitos

Se houver conflitos ao atualizar uma branch:

1. Não apague as alterações de outros integrantes.
2. Abra os arquivos indicados pelo Git.
3. Compare as versões e resolva os trechos conflitantes.
4. Salve os arquivos.
5. Execute os testes do projeto.
6. Faça um novo commit com a resolução.

## 12. Padrão de trabalho da equipe

O fluxo recomendado é:

1. Atualizar a `main`.
2. Criar uma branch para a tarefa.
3. Realizar as alterações.
4. Testar o que foi desenvolvido.
5. Adicionar os arquivos.
6. Criar um commit.
7. Enviar a branch ao GitHub.
8. Abrir um Pull Request.
9. Revisar e integrar as alterações após aprovação.

---

**Projeto:** EstudAe  
**Repositório:** https://github.com/knam-bit/EstudAe-ProjetoFinal
