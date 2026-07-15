---
description: Cria um endpoint REST do Inventra com Spring MVC, DTOs, Bean Validation, mapeamento de erros, autorização por tenant e testes do adapter web.
disable-model-invocation: true
---

Crie ou ajuste o endpoint:

$ARGUMENTS

Antes, identifique a porta de entrada e o contrato de negócio existente.

Implemente:

- rota sob `/api/v1`;
- controller fino;
- request e response DTOs;
- Bean Validation;
- mapper entre HTTP e application;
- status e headers HTTP corretos;
- tratamento de erros no padrão existente;
- autorização e tenant obtidos do contexto autenticado quando disponível;
- documentação OpenAPI se a dependência já existir;
- testes do adapter web.

Não acesse JPA repository pelo controller. Não exponha entidades de domínio ou persistência diretamente. Não aceite `organizationId` do cliente como fonte de autorização.
