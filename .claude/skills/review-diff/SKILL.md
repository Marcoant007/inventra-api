---
description: Revisa as alterações locais do Inventra antes de commit, procurando bugs, regressões, violações arquiteturais, falhas de segurança multi-tenant, migrations perigosas e testes insuficientes.
disable-model-invocation: true
context: fork
agent: Explore
---

Revise as alterações locais ainda não commitadas.

Obtenha e analise:

- `git status --short`
- `git diff --stat`
- `git diff`
- `git diff --cached`

Leia `.claude/CLAUDE.md` e `.claude/reference/definition-of-done.md`.

Priorize:

1. bugs e regressões;
2. quebra de invariantes;
3. vazamento entre tenants;
4. autorização baseada em dados enviados pelo cliente;
5. violações da arquitetura hexagonal;
6. migrations incompatíveis ou destrutivas;
7. transações e concorrência;
8. tratamento de erros;
9. testes ausentes ou frágeis;
10. complexidade desnecessária.

Não altere arquivos.

Liste apenas achados acionáveis, ordenados por severidade, com arquivo/linha, cenário de falha e correção recomendada. Depois, inclua um resumo curto e os testes que deveriam ser executados.
