# Initial Database Integration Tests

## Overview

The initial `DatabaseIntegrationTest` implementation was created to verify the backend application context, database migration execution and initial database schema.

The tests use **Spring Boot Test**, **JUnit 5**, **Flyway**, **JdbcTemplate** and **Testcontainers**.

## Test Environment

- **Database:** PostgreSQL 17
- **Container management:** Testcontainers
- **Migration management:** Flyway
- **Application context:** Spring Boot Test
- **Database queries:** JdbcTemplate

A temporary PostgreSQL container is started during the test execution. The `@ServiceConnection` annotation automatically provides the database connection details to Spring Boot.

Hibernate is configured with `ddl-auto=validate`, ensuring that the entity mappings are validated against the database schema rather than generating tables automatically.

## Test Cases

| Test | Description |
|---|---|
| `applicationContextStartsSuccessfully` | Verifies that the Spring application context starts successfully. |
| `flywayMigrationShouldBeApplied` | Checks whether the initial Flyway migration (V1) was successfully applied. |
| `allInitialTablesShouldExist` | Verifies the existence of the eight initial database tables. |

## Initial Database Schema

The initial migration creates eight tables:

- `categories`
- `products`
- `suppliers`
- `customers`
- `stock_entries`
- `stock_entry_items`
- `orders`
- `order_items`

The table existence test uses `JdbcTemplate` to query PostgreSQL's `information_schema.tables`.

## Initial Scope

This implementation focused exclusively on infrastructure validation:

- Spring application context initialization.
- Flyway migration execution.
- Initial database schema creation.

Entity persistence, relationship validation and repository query tests were added in subsequent iterations.

## Source Code

[DatabaseIntegrationTest.java — GitHub](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/DatabaseIntegrationTest.java)