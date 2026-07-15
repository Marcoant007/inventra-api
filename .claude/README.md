# Claude Code — Inventra

Este diretório contém contexto permanente, regras por tipo de arquivo e skills reutilizáveis para o backend do Inventra.

## Estrutura

- `CLAUDE.md`: contexto essencial carregado em todas as sessões.
- `rules/`: regras aplicadas conforme os arquivos em edição.
- `skills/`: fluxos executados manualmente com comandos `/...`.
- `reference/`: material de apoio lido somente quando necessário.

## Comandos disponíveis

- `/model-feature <descrição>` — modela domínio, regras e casos de uso antes do código.
- `/implement-vertical-slice <descrição>` — implementa uma entrega vertical completa.
- `/create-use-case <nome/descrição>` — cria um caso de uso na arquitetura hexagonal.
- `/create-rest-endpoint <método e rota>` — cria o adapter REST.
- `/create-persistence-adapter <agregado>` — cria o adapter PostgreSQL/JPA.
- `/create-flyway-migration <objetivo>` — cria ou revisa uma migration Flyway.
- `/test-feature <funcionalidade>` — cria a estratégia e os testes da funcionalidade.
- `/review-architecture [escopo]` — revisa limites da arquitetura sem alterar arquivos.
- `/review-diff` — revisa as alterações locais ainda não commitadas.

## Fluxo recomendado

```text
/model-feature cadastro e consulta de ativos
/implement-vertical-slice cadastrar um ativo e consultá-lo pelo id
/review-architecture asset
/review-diff
```

## Instalação

Copie a pasta `.claude` para a raiz do projeto, no mesmo nível do `pom.xml`.

Caso a pasta `.claude/skills` seja criada enquanto o Claude Code já está aberto, reinicie a sessão uma vez. Depois disso, mudanças em `SKILL.md` são detectadas automaticamente.

Use `/memory` para confirmar que `CLAUDE.md` e as regras estão sendo carregados.
