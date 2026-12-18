
package com.smartstock.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.flywaydb.core.Flyway;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Testcontainers
@SpringBootTest(properties = {
    "spring.jpa.hibernate.ddl-auto=validate",
    "spring.flyway.enabled=true"
})
class DatabaseIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
        new PostgreSQLContainer("postgres:17-alpine");

    @Autowired
    private Flyway flyway;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void applicationContextStartsSuccessfully() {
        // If the application context starts, the test passes.
    }

    @Test
    void flywayMigrationShouldBeApplied() {
        var currentMigration = flyway.info().current();

        assertNotNull(currentMigration);
        assertEquals("1", currentMigration.getVersion().getVersion());
    }

    @Test
    void allInitialTablesShouldExist() {
        Integer tableCount = jdbcTemplate.queryForObject("""
                SELECT COUNT(*)
                FROM information_schema.tables
                WHERE table_schema = 'public'
                  AND table_type = 'BASE TABLE'
                  AND table_name IN (
                      'categories',
                      'products',
                      'suppliers',
                      'customers',
                      'stock_entries',
                      'stock_entry_items',
                      'orders',
                      'order_items'
                  )
                """, Integer.class);

        assertEquals(8, tableCount);
    }
}
