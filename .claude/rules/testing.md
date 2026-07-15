---
paths:
  - "src/test/**/*.java"
---

# Testes

- Use JUnit 5 e AssertJ quando já disponíveis.
- Nomeie testes por comportamento observável.
- Estruture em Given, When, Then sem comentários redundantes.
- Domínio: testes unitários rápidos e sem Spring.
- Application: testes unitários com fakes ou mocks nas portas de saída.
- Web adapter: `@WebMvcTest` ou estratégia equivalente.
- Persistence adapter: PostgreSQL real com Testcontainers.
- Fluxos críticos: `@SpringBootTest` somente quando o valor justificar o custo.
- Teste caminho feliz, invariantes, conflitos, autorização e isolamento entre tenants.
- Não teste detalhes privados de implementação.
- Não use sleep.
- Não torne testes permissivos para fazê-los passar.
- Ao corrigir bug, escreva primeiro um teste que reproduza a falha.
- Mutation testing deve priorizar regras de domínio e casos de uso.
