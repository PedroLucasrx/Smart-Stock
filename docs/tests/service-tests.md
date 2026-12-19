# Service Unit Tests

## Overview

The service layer is tested independently using JUnit 5 and Mockito.

Repository dependencies are mocked to isolate business logic and verify interactions without requiring a database.

## Test Classes

| Test Class | Service | Test Coverage |
|---|---|---|
| `CategoryServiceTest` | `CategoryService` | Creation, retrieval by ID, missing resource, listing and empty results |
| `SupplierServiceTest` | `SupplierService` | Creation, retrieval by ID, missing resource, listing and empty results |
| `ProductServiceTest` | `ProductService` | Creation, category lookup, missing category, retrieval by ID, missing resource and listing |
| `CustomerServiceTest` | `CustomerService` | Creation, password encoding, retrieval by ID, missing resource and listing |

## Test Scenarios

The service tests cover:

- Successful resource creation.
- Successful retrieval by ID.
- `ResourceNotFoundException` when a requested resource does not exist.
- Retrieval of all resources.
- Handling of empty repository results.
- Validation of service-to-repository interactions.

Additional scenarios:

- **ProductService:** verifies that a product cannot be created when its referenced category does not exist, and that the repository is not called to save the product.
- **CustomerService:** verifies that the customer's password is encoded through `PasswordEncoder` before persistence.

## Technical Decisions

- JUnit 5 is used as the testing framework.
- Mockito isolates services from their repository dependencies.
- Unit tests do not require a database or Spring application context.
- Repository interactions are verified when they are relevant to the behavior being tested.
- Password encoding is tested to ensure that plaintext passwords are not passed directly to persistence.

## Source Code

- [CategoryServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/CategoryServiceTest.java)
- [SupplierServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/SupplierServiceTest.java)
- [ProductServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/ProductServiceTest.java)
- [CustomerServiceTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/service/CustomerServiceTest.java)

**Note:** The test classes are linked directly to their source files in the repository.