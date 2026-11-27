# Testes de Sabotagem — EstudAê

## Objetivo
Verificar se o aplicativo consegue lidar com diferentes situações durante o carregamento e o gerenciamento das matérias.

### Teste 1 — Lista vazia
- **Ação:** Abrir o aplicativo sem nenhuma matéria cadastrada.
- **Resultado esperado:** O aplicativo deve apresentar o estado `Vazio`, mostrando a mensagem "Nenhuma matéria cadastrada."

### Teste 2 — Carregamento com sucesso
- **Ação:** Cadastrar uma ou mais matérias e abrir a tela de matérias.
- **Resultado esperado:** O aplicativo deve apresentar o estado `Sucesso` e mostrar as matérias cadastradas.

### Teste 3 — Falha ao carregar matérias
- **Ação:** Simular uma exceção durante a consulta das matérias no banco de dados.
- **Resultado esperado:** O ViewModel deve capturar o erro com `try/catch` e apresentar o estado `Erro`, sem fechar o aplicativo inesperadamente.

### Teste 4 — Tentar novamente após um erro
- **Ação:** Após uma falha no carregamento, corrigir a causa do erro e clicar em "Tentar novamente".
- **Resultado esperado:** O aplicativo deve tentar carregar as matérias novamente e apresentar o estado correspondente ao resultado.

### Teste 5 — Adicionar e excluir matéria
- **Ação:** Cadastrar uma matéria e depois excluí-la.
- **Resultado esperado:** A lista deve ser atualizada corretamente. Se não houver outras matérias, o aplicativo deve apresentar o estado `Vazio`.

## Conclusão
Os testes foram planejados para verificar os estados de carregamento, vazio, sucesso e erro, além do tratamento de exceções e da recuperação após falhas.

**Observação:** Os resultados descritos são os resultados esperados. Cada teste deve ser executado para confirmar seu funcionamento.