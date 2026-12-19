# Testes de Integração do Banco de Dados — Versão Inicial

## Visão Geral

A implementação inicial da classe `DatabaseIntegrationTest` foi criada para verificar a inicialização do contexto da aplicação, a execução das migrations e a estrutura inicial do banco de dados.

Os testes utilizam **Spring Boot Test**, **JUnit 5**, **Flyway**, **JdbcTemplate** e **Testcontainers**.

## Ambiente de Testes

- **Banco de dados:** PostgreSQL 17
- **Gerenciamento de containers:** Testcontainers
- **Gerenciamento de migrations:** Flyway
- **Contexto da aplicação:** Spring Boot Test
- **Consultas ao banco:** JdbcTemplate

Um container temporário do PostgreSQL é iniciado durante a execução dos testes. A anotação `@ServiceConnection` fornece automaticamente os dados de conexão ao Spring Boot.

O Hibernate utiliza `ddl-auto=validate`, garantindo que os mapeamentos das entidades sejam validados em relação ao esquema do banco, sem gerar tabelas automaticamente.

## Cenários Testados

| Teste | Descrição |
|---|---|
| `applicationContextStartsSuccessfully` | Verifica se o contexto da aplicação Spring é inicializado corretamente. |
| `flywayMigrationShouldBeApplied` | Verifica se a migration inicial do Flyway (V1) foi aplicada. |
| `allInitialTablesShouldExist` | Verifica a existência das oito tabelas iniciais do banco de dados. |

## Estrutura Inicial do Banco

A migration inicial cria oito tabelas:

- `categories`
- `products`
- `suppliers`
- `customers`
- `stock_entries`
- `stock_entry_items`
- `orders`
- `order_items`

O teste de existência das tabelas utiliza o `JdbcTemplate` para consultar a tabela `information_schema.tables` do PostgreSQL.

## Escopo Inicial

Esta implementação foi focada exclusivamente na validação da infraestrutura:

- Inicialização do contexto Spring.
- Execução das migrations do Flyway.
- Criação do esquema inicial do banco de dados.

Os testes de persistência das entidades, validação dos relacionamentos e consultas dos repositories foram adicionados em etapas posteriores.

## Código-fonte

[DatabaseIntegrationTest.java — GitHub](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/DatabaseIntegrationTest.java)