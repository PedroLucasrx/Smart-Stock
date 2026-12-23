## V 0.0
### Initial project structure

## V 0.1
### Backend Maven configuration completed and compilation working correctly
### Creation of versioning files

## V 0.2
### Docker Compose configuration with database
### Creation of `.env` and `.env.example` files

## V 0.3
### Addition of the Flyway dependency
### Flyway configuration for database schema versioning and evolution
### Creation of migration V1 with the 8 initial tables, relationships, and integrity constraints
### Creation of empty classes for the 8 initial tables
### Test to verify that the created entities exactly match the schema created in PostgreSQL

## V 0.4
### Addition of Testcontainers dependencies
### Creation of an integration test using PostgreSQL in a temporary container
### Validation of Flyway migrations and creation of the eight tables
### Verification of Spring application context initialization with PostgreSQL

## V 0.4.2
### Creation of documentation for the entity-relationship model
### Documentation of modeling decisions regarding pricing, quantities, and the product-supplier relationship
### Inclusion of an AI usage disclosure in the documentation

## V 0.5
### Implementation of the eight JPA entities corresponding to the database tables
### Mapping of relationships between entities
### Implementation of the eight repositories using Spring Data JPA
### Validation of entity mappings and repositories through build tests

## V 1.0
### Implementation of REST endpoints for creating, retrieving by ID, and listing Category, Supplier, Product, and Customer resources
### Creation of request and response DTOs for data transfer between application layers
### Implementation of input validation using Jakarta Bean Validation
### Implementation of global exception handling with standardized HTTP responses
### Configuration of BCrypt password encoding for customers before persistence
### Implementation of unit tests for the four services using JUnit 5 and Mockito
### Implementation of controller tests using MockMvc
### Expansion of integration tests to validate entity persistence, JPA relationships, and custom repository methods
### Creation of test suite documentation in English and Portuguese

## V 1.1
### Initialization of the frontend project using Angular with Standalone architecture
### Configuration of the development environment with Node.js 20 and Angular CLI 17
### Implementation of the initial `/products` route with automatic redirection from the root route
### Creation of the products component (`ProductsComponent`)
### Creation of the TypeScript `Product` interface to represent data returned by the API
### Configuration of HttpClient for communication with the backend
### Implementation of `ProductService` with methods for listing and retrieving products by ID
### Configuration of development and production environments to centralize the API URL
### Integration of the Angular frontend with the backend REST product endpoints
### Implementation of the product listing using data retrieved directly from the API
### Global CORS configuration in the backend to allow requests originating from the Angular frontend
### Validation of frontend-backend communication through HTTP requests

## V 1.2
### Implementation of loading, error, and empty states on the products page
### Validation of product display using data registered in PostgreSQL through the integration between Angular and the REST API