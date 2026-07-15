---
paths:
  - "src/main/java/**/*Controller.java"
  - "src/main/java/**/adapter/in/web/**/*.java"
  - "src/main/java/**/api/**/*.java"
---

# API REST

- Base path: `/api/v1`.
- Controllers devem ser finos.
- Use DTOs específicos para entrada e saída.
- Use `@Valid` e constraints do Bean Validation.
- Não exponha stack trace, entidade JPA ou detalhes internos.
- Use `201 Created` com `Location` em criação.
- Use `204 No Content` somente quando não houver corpo útil.
- Use `404` para recurso inexistente no tenant corrente.
- Use `409` para conflito de unicidade ou estado.
- Use `422` somente quando houver semântica de negócio que justifique.
- Padronize erros com código estável, mensagem, timestamp, path e detalhes de campos.
- Não coloque regra de negócio no controller.
- Não confie em `organizationId` enviado no corpo ou query string para autorização.
