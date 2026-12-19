# Testes de Integração do Banco de Dados — Versão Completa

## Visão Geral

O `DatabaseIntegrationTest` valida a camada de persistência utilizando um banco PostgreSQL real, executado em um container Docker temporário por meio do Testcontainers.

A suíte utiliza:
- **JUnit 5** para execução dos testes.
- **Spring Boot Test** para inicialização do contexto da aplicação.
- **Testcontainers** para disponibilizar uma instância isolada do PostgreSQL.
- **Flyway** para executar as migrations do banco.
- **JdbcTemplate** e **JPA** para inspecionar e validar a persistência.

## Configuração do Banco

- PostgreSQL 17 (`postgres:17-alpine`).
- Container temporário gerenciado pelo Testcontainers.
- Conexão com o Spring configurada por meio de `@ServiceConnection`.
- Validação do esquema pelo Hibernate com `ddl-auto=validate`.
- Migrations do Flyway habilitadas.

## Cobertura dos Testes

### 1. Aplicação e Migrations

- Inicialização bem-sucedida do contexto da aplicação.
- Aplicação da migration esperada pelo Flyway.
- Verificação da existência das oito tabelas iniciais.

### 2. Persistência das Entidades

A persistência e recuperação são testadas para as oito entidades:

- Category
- Supplier
- Customer
- Product
- StockEntry
- StockEntryItem
- Order
- OrderItem

### 3. Relacionamentos entre Entidades

Os testes validam a persistência e recuperação dos relacionamentos mapeados:

- Category e Product
- Supplier e StockEntry
- StockEntry e StockEntryItem
- Product e StockEntryItem
- Customer e Order
- Order e OrderItem
- Product e OrderItem

As coleções inversas também são verificadas quando aplicável.

### 4. Valores Gerados pelo Banco

Os testes verificam valores gerados pelo próprio banco de dados, incluindo timestamps e valores padrão.

O contexto de persistência é limpo quando necessário para garantir que os valores sejam recuperados do banco, em vez de reutilizados do cache de primeiro nível.

### 5. Consultas dos Repositories

Os métodos personalizados dos repositories são testados:

| Repository | Métodos |
|---|---|
| CustomerRepository | `findByEmail`, `existsByEmail` |
| ProductRepository | `findBySku`, `existsBySku`, `findByCategoryId` |
| StockEntryRepository | `findBySupplierId` |
| StockEntryItemRepository | `findByStockEntryId`, `findByProductId` |
| OrderRepository | `findByCustomerId`, `findByStatus` |
| OrderItemRepository | `findByOrderId`, `findByProductId` |

## Decisões Técnicas

- Uma instância real do PostgreSQL é utilizada em vez de um banco em memória para validar a compatibilidade com o banco utilizado pelo projeto.
- `ddl-auto=validate` verifica se os mapeamentos JPA correspondem ao esquema do banco, sem permitir que o Hibernate gere ou modifique as tabelas.
- `@Transactional` permite acessar relacionamentos com carregamento LAZY dentro da transação.
- `EntityManager.clear()` é utilizado quando é necessário recuperar valores gerados pelo banco.
- Os testes dos repositories priorizam métodos de consulta personalizados, em vez de operações herdadas de `JpaRepository`.

## Código-Fonte

[DatabaseIntegrationTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/DatabaseIntegrationTest.java)

**Observação:** O link aponta para a versão atual da classe de testes, que contém a cobertura ampliada.