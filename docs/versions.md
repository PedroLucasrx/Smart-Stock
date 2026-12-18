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