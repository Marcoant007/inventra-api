---
description: Cria ou revisa uma migration Flyway segura para PostgreSQL no Inventra, considerando multi-tenancy, constraints, índices, dados existentes e rollback operacional.
disable-model-invocation: true
---

Crie ou revise uma migration para:

$ARGUMENTS

Antes de escrever:

1. liste as migrations existentes em ordem;
2. inspecione o modelo JPA e consultas afetadas;
3. determine se haverá dados existentes;
4. escolha o próximo versionamento conforme o padrão do projeto.

Checklist:

- SQL compatível com PostgreSQL;
- `organization_id` em tabelas do tenant;
- PKs, FKs, NOT NULL e unique constraints coerentes;
- unicidade por tenant quando aplicável;
- índices alinhados às consultas reais;
- timestamps com semântica clara;
- nenhuma exclusão em cascata de histórico;
- nenhuma alteração de migration já aplicada;
- expansão segura para colunas obrigatórias em tabelas existentes.

Explique riscos de lock, dados incompatíveis e estratégia de implantação. Não execute comandos destrutivos sem autorização explícita.
