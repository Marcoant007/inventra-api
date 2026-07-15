---
paths:
  - "src/main/java/**/*.java"
---

# Regras Java

- Use o nível de linguagem definido no `pom.xml`.
- Prefira código explícito e legível a abstrações prematuras.
- Use `record` para DTOs e value objects imutáveis quando apropriado.
- Valide argumentos e invariantes na fronteira correta.
- Não retorne `null` para coleções.
- Evite `Optional` em campos e parâmetros; use-o com parcimônia em retornos.
- Não capture `Exception` genericamente sem tratamento real.
- Não use exceptions para fluxo normal.
- Mensagens técnicas e nomes no código em inglês.
- Classes devem possuir responsabilidade única e nomes orientados ao domínio.
- Não crie interfaces para todas as classes; crie portas onde existe uma fronteira.
- Não use Lombok `@Data` em domínio.
- Não adicione dependência sem verificar se o projeto já oferece solução equivalente.
