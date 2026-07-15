---
paths:
  - "src/main/java/**/*.java"
---

# Arquitetura hexagonal

- Domínio e aplicação formam o núcleo.
- O núcleo não depende de adapters.
- `domain` não pode importar `org.springframework.*`, `jakarta.persistence.*` ou Jackson.
- Portas de entrada expressam capacidades de negócio.
- Portas de saída expressam necessidades externas do caso de uso.
- Controllers convertem HTTP em comandos e chamam uma porta de entrada.
- Adapters de persistência implementam portas de saída.
- Entidades JPA ficam no adapter de persistência.
- Mappers de persistência ficam no adapter.
- Não permita que `JpaRepository` atravesse para application ou domain.
- Dependências entre capacidades devem ocorrer por portas ou serviços de domínio explícitos.
- Evite um pacote global `service`, `repository`, `controller` ou `entity`.
- Organize primeiro por capacidade de negócio e depois por camada hexagonal.
