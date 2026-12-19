# Controller Tests

## Overview

The REST controllers are tested using Spring Boot's `@WebMvcTest`, MockMvc, JUnit 5 and Mockito.

The tests validate HTTP behavior independently from the service and database layers.

## Test Classes

| Test Class | Controller | Base Route |
|---|---|---|
| `CategoryControllerTest` | `CategoryController` | `/api/categories` |
| `SupplierControllerTest` | `SupplierController` | `/api/suppliers` |
| `ProductControllerTest` | `ProductController` | `/api/products` |
| `CustomerControllerTest` | `CustomerController` | `/api/customers` |

## Test Coverage

Each controller has four tests covering the main endpoint behaviors:

- Successful resource creation (`POST`), returning HTTP 201.
- Successful retrieval by ID (`GET`), returning HTTP 200.
- Successful resource listing (`GET`), returning HTTP 200.
- Invalid request handling, returning HTTP 400.

The tests also verify response payloads and request validation where applicable.

## Technical Decisions

- `@WebMvcTest` loads the MVC components required to test the selected controller.
- MockMvc simulates HTTP requests without starting a real web server.
- Mockito isolates controllers by replacing service dependencies with mocks.
- `@MockitoBean` provides the mocked service beans in the Spring test context.
- Request validation is exercised through the actual MVC request-processing pipeline.

## Source Code

- [CategoryControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/CategoryControllerTest.java)
- [SupplierControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/SupplierControllerTest.java)
- [ProductControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/ProductControllerTest.java)
- [CustomerControllerTest.java](https://github.com/PedroLucasrx/Smart-Stock/blob/main/backend/src/test/java/com/smartstock/backend/controller/CustomerControllerTest.java)

**Note:** Each controller test class currently contains four test cases.