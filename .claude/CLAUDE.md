# Inventra API

## Produto

Inventra é uma plataforma SaaS para gestão de ativos, equipamentos e inventários empresariais.

O produto deve permitir saber:

- quais ativos a organização possui;
- onde cada ativo está;
- quem possui sua custódia;
- sua condição física e seu status operacional;
- todo o histórico de movimentações;
- divergências encontradas em inventários físicos.

O primeiro fluxo de negócio é:

`cadastrar ativo -> consultar ativo -> transferir ativo -> consultar histórico`.

## Stack e execução

- Leia `pom.xml` antes de propor dependências, versões ou comandos.
- Use a versão de Java configurada no projeto.
- Use Maven Wrapper quando estiver disponível.
- Banco principal: PostgreSQL.
- Migrations: Flyway.
- Framework: Spring Boot com Spring MVC e Bean Validation.
- Não introduza mensageria, cache ou novas bibliotecas sem necessidade concreta.

Comandos usuais:

- Windows: `mvnw.cmd test` e `mvnw.cmd verify`
- Unix/Git Bash: `./mvnw test` e `./mvnw verify`
- Sem wrapper: `mvn test` e `mvn verify`

## Arquitetura

Use arquitetura hexagonal organizada por capacidade de negócio.

Estrutura de referência:

```text
<base-package>/
  asset/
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
  inventory/
  location/
  organization/
  movement/
  maintenance/
  shared/
  configuration/
```

`application/` mantém as subpastas `port/in/`, `port/out/` e `service/` — cada porta de entrada (`XxxCommand`, `XxxUseCase`) e de saída (`XxxPort`) fica agrupada de verdade, mesmo quando só existe um arquivo ali por enquanto. `adapter/`, por outro lado, **não** tem subpasta `in`/`out`: os adapters já ficam direto em `web/`, `persistence/` etc. — o próprio nome do adapter já entrega se é de entrada ou de saída (`web` aciona a aplicação, `persistence` é acionado por ela), então não faz sentido duplicar essa informação em mais um nível de pasta.

Dentro de `web/` e `persistence/`, organize por papel técnico:
- `web/`: `controller/` (os `@RestController`), `dto/` (request/response, sufixo `Dto`), `mapper/` (conversão DTO ↔ domínio/comando).
- `persistence/`: `entity/` (`@Entity` JPA), `repository/` (`JpaRepository`), `adapter/` (implementação da porta de saída, sufixo `PersistenceAdapter`), `mapper/` (conversão entidade ↔ domínio).

Ver `organization/` como referência já implementada.

Regras obrigatórias:

- `domain` não importa Spring, JPA, Jackson ou classes de infraestrutura.
- `application` não importa adapters.
- adapters dependem das portas e do domínio.
- controllers não acessam repositories diretamente.
- entidades JPA não são entidades de domínio.
- mapeamento entre domínio e persistência (e entre domínio e DTO de API) é feito por uma classe de mapper explícita (ex: `XxxEntityMapper`, `XxxWebMapper`), não por métodos privados inline no adapter/controller — mesmo quando o tipo ainda tem poucos campos.
- wiring de serviços deve ficar em configuração ou adapter.
- não criar abstrações genéricas sem um segundo caso real de uso.
- preservar nomes de negócio em inglês no código e português nas explicações.

## Domínio

Diferencie sempre:

- `physicalCondition`: NEW, GOOD, FAIR, DAMAGED, IRRECOVERABLE.
- `operationalStatus`: AVAILABLE, IN_USE, LOANED, RESERVED, IN_MAINTENANCE, STORED, NOT_FOUND, LOST, STOLEN, DEACTIVATED, DISPOSED.
- `location`: local físico atual.
- `custodian`: pessoa ou setor responsável pela custódia.
- `administrativeDestination`: etapa administrativa, como aguardando descarte.

Não use `notes` para representar estado estruturado.

Toda mudança relevante do ativo deve gerar um registro histórico de negócio. Auditoria técnica não substitui `AssetMovement`.

Invariantes iniciais:

- patrimônio é único por organização;
- serial, quando presente, não pode ser duplicado na mesma organização;
- ativo descartado não pode ser transferido ou entregue;
- ativo em manutenção não pode ficar disponível;
- movimentações históricas não são apagadas silenciosamente;
- ativos com histórico não devem ser removidos fisicamente;
- toda consulta e alteração deve respeitar o tenant da organização.

Leia `.claude/reference/domain-glossary.md` quando a tarefa envolver modelagem.

## API

- Rotas versionadas em `/api/v1`.
- Requests e responses são DTOs; não exponha entidades JPA.
- Use Bean Validation na borda.
- Erros devem ter formato consistente.
- Use status HTTP semanticamente corretos.
- IDs internos devem ser UUID, salvo decisão explícita diferente.
- Datas e horas de eventos devem usar `Instant`.
- Não aceite `organizationId` do payload como fonte de autorização.
- Paginação deve ser usada em listas potencialmente grandes.

## Banco

- Toda alteração de schema passa por Flyway.
- Não use `ddl-auto=create` ou `update`.
- Migrations aplicadas são imutáveis; crie uma nova migration para correções.
- Tabelas multi-tenant devem possuir `organization_id`.
- Índices e restrições devem refletir invariantes reais.
- Evite exclusão em cascata de histórico.

## Qualidade

Antes de concluir uma alteração:

1. verifique o diff;
2. execute os testes relevantes;
3. execute `verify` quando viável;
4. informe o que foi alterado;
5. informe testes executados e qualquer limitação.

Não masque falhas removendo testes, validações ou regras.

Consulte `.claude/reference/definition-of-done.md` antes de declarar uma feature concluída.
