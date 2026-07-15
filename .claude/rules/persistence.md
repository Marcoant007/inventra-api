---
paths:
  - "src/main/java/**/adapter/out/persistence/**/*.java"
  - "src/main/java/**/*Jpa*.java"
  - "src/main/java/**/*Entity.java"
  - "src/main/resources/db/migration/*.sql"
---

# Persistência

- PostgreSQL é a fonte de verdade.
- Entidades JPA são modelos de persistência, não modelos de domínio.
- Use mapeamento explícito entre JPA e domínio.
- Restrições de unicidade devem incluir `organization_id` quando o escopo for por tenant.
- Considere índices para consultas por organização, patrimônio, serial, status, local e responsável.
- Evite `EAGER` por padrão.
- Evite relacionamentos bidirecionais sem necessidade comprovada.
- Não use cascade remove em histórico.
- Migrations aplicadas nunca são alteradas.
- Toda migration deve ser segura para ambientes com dados.
- Não use `ddl-auto=update`.
