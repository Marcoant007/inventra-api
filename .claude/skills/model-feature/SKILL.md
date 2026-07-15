---
description: Modela uma funcionalidade do Inventra antes da implementação, identificando linguagem de domínio, invariantes, agregado, casos de uso, eventos, portas, endpoints, persistência, riscos e critérios de aceite. Use quando o usuário pedir análise ou desenho de uma nova feature.
disable-model-invocation: true
---

Modele a seguinte funcionalidade do Inventra:

$ARGUMENTS

Leia antes:

- `.claude/CLAUDE.md`
- `.claude/reference/domain-glossary.md`

Não escreva código ainda, salvo se o usuário pedir explicitamente.

Entregue:

1. problema e objetivo;
2. atores e permissões;
3. linguagem de domínio;
4. fluxo principal;
5. fluxos alternativos e erros;
6. invariantes;
7. agregado, entidades e value objects;
8. comandos, consultas e eventos;
9. portas de entrada e saída;
10. proposta de endpoints;
11. impacto no banco e migrations;
12. estratégia de testes;
13. riscos e decisões em aberto;
14. menor slice vertical que entrega valor;
15. critérios de aceite verificáveis.

Diferencie claramente hipótese de requisito confirmado. Evite transformar o produto em ERP ou adicionar infraestrutura sem necessidade.
