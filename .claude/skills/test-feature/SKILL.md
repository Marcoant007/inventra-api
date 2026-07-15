---
description: Planeja e implementa testes para uma funcionalidade do Inventra, cobrindo domínio, application, web, persistência, integração, isolamento multi-tenant e mutation testing.
disable-model-invocation: true
---

Crie ou melhore os testes para:

$ARGUMENTS

Primeiro, leia o código e identifique comportamentos, invariantes e riscos. Depois, monte uma matriz de cobertura pequena e objetiva.

Prioridade:

1. regras de domínio;
2. decisões do caso de uso;
3. isolamento entre organizações;
4. conflitos e transições inválidas;
5. contrato HTTP;
6. mapeamento e constraints de persistência;
7. regressão do bug, quando aplicável.

Use:

- testes unitários sem Spring para domínio;
- fakes ou mocks nas portas para application;
- teste de slice para web;
- PostgreSQL/Testcontainers para persistência;
- teste de integração completo apenas para fluxos críticos.

Não teste getters, detalhes privados ou comportamento do framework. Execute os testes e informe lacunas reais.
