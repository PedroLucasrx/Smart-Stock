# Test Documentation

This directory contains the documentation for the SmartStock automated test suites.

The documentation is divided into three areas:

## Database Integration Tests

Tests the persistence layer using PostgreSQL and Testcontainers, including entity mappings, relationships, database migrations and custom repository queries.

- [Initial Database Integration Tests](database-integration-initial.md)
- [Complete Database Integration Tests](database-integration-complete.md)

## Service Unit Tests

Documents the unit tests for the service layer, covering business logic, repository interactions, resource retrieval and password encoding.

- [Service Unit Tests](service-tests.md)

## Controller Tests

Documents the REST controller tests using MockMvc, covering HTTP responses, endpoint behavior and request validation.

- [Controller Tests](controller-tests.md)

## Running the Tests

From the backend directory, execute:

```bash
./mvnw clean verify
```

To run a specific test class:

```bash
./mvnw -Dtest=CategoryServiceTest test
```

Replace `CategoryServiceTest` with the desired test class.