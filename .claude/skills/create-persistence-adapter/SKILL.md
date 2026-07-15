---
description: Cria um adapter de persistência PostgreSQL/JPA para um agregado do Inventra, com porta de saída, entidade JPA separada, mapper, repository, migration e testes com Testcontainers.
disable-model-invocation: true
---

Crie ou ajuste o adapter de persistência para:

$ARGUMENTS

Fluxo:

1. leia o agregado e a porta de saída;
2. verifique migrations e tabelas existentes;
3. crie ou ajuste a migration Flyway;
4. crie entidade JPA separada do domínio;
5. crie Spring Data repository somente dentro do adapter;
6. implemente o adapter da porta de saída;
7. crie mapper explícito e testável;
8. aplique `organization_id` em consultas e constraints;
9. trate ausência e conflitos sem vazar detalhes JPA;
10. crie testes com PostgreSQL/Testcontainers;
11. execute os testes.

Evite `EAGER`, relações bidirecionais e cascatas destrutivas. Não altere migrations já aplicadas.
