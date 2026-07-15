---
description: Implementa uma funcionalidade vertical completa no backend Inventra usando Spring Boot, arquitetura hexagonal, PostgreSQL, Flyway e testes. Use somente quando o usuário solicitar explicitamente implementar uma feature.
disable-model-invocation: true
---

Implemente a entrega vertical:

$ARGUMENTS

Antes de alterar arquivos:

1. leia `.claude/CLAUDE.md`;
2. leia `.claude/reference/domain-glossary.md`;
3. inspecione `pom.xml`, a estrutura existente e convenções já adotadas;
4. localize implementações semelhantes;
5. apresente um plano curto e objetivo.

Durante a implementação:

- preserve arquitetura hexagonal por capacidade;
- mantenha domínio e application independentes de Spring/JPA;
- crie somente as abstrações necessárias;
- modele invariantes no núcleo;
- adicione migration Flyway quando o schema mudar;
- use DTOs e validação na borda;
- mantenha isolamento por organização;
- registre eventos históricos de negócio quando houver movimentação;
- não adicione dependências ou infraestrutura sem justificar;
- não altere contratos públicos fora do escopo sem avisar.

Inclua testes proporcionais ao risco:

- domínio;
- caso de uso;
- web adapter;
- persistence adapter com PostgreSQL/Testcontainers, quando aplicável.

Ao final:

1. execute os testes relevantes;
2. execute `verify` quando viável;
3. revise `git diff`;
4. compare com `.claude/reference/definition-of-done.md`;
5. resuma arquivos alterados, decisões, testes e limitações.
