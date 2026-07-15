---
description: Revisa o código do Inventra em modo somente leitura, procurando violações de arquitetura hexagonal, acoplamento com framework, vazamento de JPA, mistura de responsabilidades e inconsistências de domínio.
disable-model-invocation: true
context: fork
agent: Explore
---

Faça uma revisão somente leitura da arquitetura.

Escopo solicitado: $ARGUMENTS

Leia:

- `.claude/CLAUDE.md`
- `.claude/reference/domain-glossary.md`
- `.claude/reference/definition-of-done.md`

Inspecione a estrutura, imports e dependências. Procure:

- domínio importando Spring, JPA ou Jackson;
- application dependendo de adapters;
- controllers acessando repositories;
- entidades JPA expostas na API ou usadas como domínio;
- regras de negócio na borda ou persistência;
- portas sem fronteira real;
- pacotes organizados apenas por camada técnica;
- acoplamento entre capacidades;
- histórico de negócio substituído por auditoria técnica;
- falhas de isolamento multi-tenant;
- abstrações prematuras e duplicação relevante;
- ausência de testes para invariantes.

Não altere arquivos.

Reporte achados por severidade: CRITICAL, HIGH, MEDIUM e LOW. Para cada achado, informe evidência com arquivo/linha, impacto e correção mínima. Se não encontrar problemas, diga explicitamente o que foi verificado.
