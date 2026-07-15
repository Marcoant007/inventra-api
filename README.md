# Inventra API

Inventra é uma plataforma SaaS para gestão de ativos, equipamentos e inventários empresariais.

O objetivo do produto é sempre saber, para cada ativo de uma organização:

- **o que** a organização possui;
- **onde** o ativo está;
- **quem** tem sua custódia;
- **qual sua condição** física e **status operacional**;
- **todo o histórico** de movimentações;
- **divergências** encontradas em inventários físicos.

## Fluxo de negócio

O primeiro fluxo de negócio suportado é:

```
cadastrar ativo → consultar ativo → transferir ativo → consultar histórico
```

Cada movimentação relevante do ativo gera um registro histórico de negócio (`AssetMovement`) — auditoria técnica não substitui esse histórico.

## Stack

| Camada         | Tecnologia                              |
|----------------|------------------------------------------|
| Linguagem      | Java 26                                   |
| Framework      | Spring Boot (MVC + Bean Validation)       |
| Persistência   | PostgreSQL + Spring Data JPA              |
| Migrations     | Flyway                                    |
| Segurança      | Spring Security / OAuth2 Resource Server  |
| Testes         | JUnit + Testcontainers                    |
| Build          | Maven (com Maven Wrapper)                 |

## Arquitetura

O projeto segue **arquitetura hexagonal organizada por capacidade de negócio** (não por camada técnica global). Cada capacidade (`organization`, `asset`, `movement`, ...) carrega seu próprio núcleo de domínio/aplicação e seus próprios adapters:

```text
com.spring.inventraapi/
  organization/
    domain/
    application/
      port/in/
      port/out/
      service/
    adapter/
      web/
        controller/
        dto/
        mapper/
      persistence/
        entity/
        repository/
        adapter/
        mapper/
  asset/
  movement/
  shared/
  configuration/
```

Regras principais:

- `domain` não conhece Spring, JPA ou Jackson.
- `application` não conhece adapters.
- controllers nunca acessam repositórios diretamente.
- entidades JPA não são entidades de domínio — o mapeamento é feito por mappers explícitos.
- `organizationId` nunca vem do payload do cliente, sempre do contexto autenticado.

Veja `.claude/rules/` para o detalhamento completo das regras de arquitetura, API, persistência e testes.

## Rodando localmente

Pré-requisitos: Docker (para o PostgreSQL local via `compose.yaml`).

```bash
# Windows
mvnw.cmd spring-boot:run

# Unix / Git Bash
./mvnw spring-boot:run
```

O `spring-boot-docker-compose` sobe o Postgres automaticamente a partir do `compose.yaml`. As migrations Flyway rodam na inicialização.

### Testes

```bash
# Windows
mvnw.cmd test
mvnw.cmd verify

# Unix / Git Bash
./mvnw test
./mvnw verify
