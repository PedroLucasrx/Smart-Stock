# Complete Database Integration Tests

## Overview

The `DatabaseIntegrationTest` validates the persistence layer using a real PostgreSQL database running in a temporary Docker container through Testcontainers.

The test suite uses:
- **JUnit 5** for test execution.
- **Spring Boot Test** to load the application context.
- **Testcontainers** to provide an isolated PostgreSQL instance.
- **Flyway** to apply database migrations.
- **JdbcTemplate** and **JPA** to inspect and validate persistence behavior.

## Database Configuration

- PostgreSQL 17 (`postgres:17-alpine`).
- Temporary database container managed by Testcontainers.
- Spring connection configured through `@ServiceConnection`.
- Hibernate schema validation enabled with `ddl-auto=validate`.
- Flyway migrations enabled.

## Test Coverage

### 1. Application and Migration

- Application context starts successfully.
- Flyway applies the expected migration.
- All eight initial database tables exist.

### 2. Entity Persistence

Persistence and retrieval are tested for the eight entities:

- Category
- Supplier
- Customer
- Product
- StockEntry
- StockEntryItem
- Order
- OrderItem

### 3. Entity Relationships

The tests validate the persistence and retrieval of the mapped relationships:

- Category and Product
- Supplier and StockEntry
- StockEntry and StockEntryItem
- Product and StockEntryItem
- Customer and Order
- Order and OrderItem
- Product and OrderItem

Inverse collections are also checked where applicable.

### 4. Database-Generated Values

The tests verify database-generated values, including timestamps and default values.

The persistence context is cleared when necessary to ensure that values are retrieved from the database rather than reused from the first-level cache.

### 5. Repository Queries

Custom repository methods are tested for:

| Repository | Methods |
|---|---|
| CustomerRepository | `findByEmail`, `existsByEmail` |
| ProductRepository | `findBySku`, `existsBySku`, `findByCategoryId` |
| StockEntryRepository | `findBySupplierId` |
| StockEntryItemRepository | `findByStockEntryId`, `findByProductId` |
| OrderRepository | `findByCustomerId`, `findByStatus` |
| OrderItemRepository | `findByOrderId`, `findByProductId` |

## Technical Decisions

- A real PostgreSQL instance is used instead of an in-memory database to validate compatibility with the project's database engine.
- `ddl-auto=validate` checks whether the JPA mappings match the database schema without allowing Hibernate to generate or modify the schema.
- `@Transactional` allows tests to access lazy-loaded relationships within the transaction.
- `EntityManager.clear()` is used when database-generated values need to be reloaded.
- Repository tests focus on custom query methods rather than inherited `JpaRepository` operations.

## Source Code

[DatabaseIntegrationTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/DatabaseIntegrationTest.java)

**Note:** The source link points to the current version of the test class, which includes the expanded test coverage.