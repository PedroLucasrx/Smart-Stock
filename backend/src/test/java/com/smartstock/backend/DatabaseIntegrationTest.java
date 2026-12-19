
package com.smartstock.backend;

import com.smartstock.backend.entity.*;
import com.smartstock.backend.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.flywaydb.core.Flyway;

import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;

import com.smartstock.backend.entity.OrderItem;
import com.smartstock.backend.repository.OrderItemRepository;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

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
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private StockEntryRepository stockEntryRepository;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private StockEntryItemRepository stockEntryItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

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

    @Test
    @Transactional
    void productShouldBePersistedWithCategoryRelationship() {
        // Arrange
        Category category = new Category();
        category.setName("Electronics " + UUID.randomUUID());
        category.setDescription("Electronic products");

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Test Product");
        product.setDescription("Product created during integration testing");
        product.setPrice(new BigDecimal("99.90"));

        // Act
        Product savedProduct = productRepository.saveAndFlush(product);

        Product retrievedProduct = productRepository
            .findById(savedProduct.getId())
            .orElse(null);

        // Assert
        assertNotNull(retrievedProduct);
        assertNotNull(retrievedProduct.getCategory());
        assertEquals(savedCategory.getId(), retrievedProduct.getCategory().getId());
        assertEquals(savedCategory.getName(), retrievedProduct.getCategory().getName());
    }

    @Test
    void categoryShouldBePersistedAndRetrievedSuccessfully() {
        // Arrange
        Category category = new Category();
        category.setName("Test Category " + UUID.randomUUID());
        category.setDescription("Category created during integration testing");

        // Act
        Category savedCategory = categoryRepository.saveAndFlush(category);

        Category retrievedCategory = categoryRepository
            .findById(savedCategory.getId())
            .orElse(null);

        // Assert
        assertNotNull(savedCategory.getId());
        assertNotNull(retrievedCategory);
        assertEquals(savedCategory.getName(), retrievedCategory.getName());
        assertEquals(category.getDescription(), retrievedCategory.getDescription());
    }

    @Test
    @Transactional
    void stockEntryShouldBePersistedWithSupplierRelationship() {
        // Arrange
        Supplier supplier = new Supplier();
        supplier.setName("Test Supplier " + UUID.randomUUID());
        supplier.setPhone("21999999999");

        Supplier savedSupplier = supplierRepository.saveAndFlush(supplier);

        StockEntry stockEntry = new StockEntry();
        stockEntry.setSupplier(savedSupplier);

        // Act
        StockEntry savedStockEntry = stockEntryRepository.saveAndFlush(stockEntry);

        entityManager.clear();

        StockEntry retrievedStockEntry = stockEntryRepository
            .findById(savedStockEntry.getId())
            .orElse(null);

        // Assert
        assertNotNull(retrievedStockEntry);
        assertNotNull(retrievedStockEntry.getSupplier());
        assertEquals(savedSupplier.getId(), retrievedStockEntry.getSupplier().getId());
        assertEquals(savedSupplier.getName(), retrievedStockEntry.getSupplier().getName());
        assertNotNull(retrievedStockEntry.getReceivedAt());
        assertNotNull(retrievedStockEntry.getCreatedAt());
    }


    @Test
    @Transactional
    void stockEntryItemShouldBePersistedWithStockEntryAndProductRelationships() {
        // Arrange
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());
        category.setDescription("Test category");

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Test Product");
        product.setDescription("Product for stock entry testing");
        product.setPrice(new BigDecimal("99.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Supplier supplier = new Supplier();
        supplier.setName("Supplier " + UUID.randomUUID());
        supplier.setPhone("21999999999");

        Supplier savedSupplier = supplierRepository.saveAndFlush(supplier);

        StockEntry stockEntry = new StockEntry();
        stockEntry.setSupplier(savedSupplier);

        StockEntry savedStockEntry = stockEntryRepository.saveAndFlush(stockEntry);

        StockEntryItem item = new StockEntryItem();
        item.setStockEntry(savedStockEntry);
        item.setProduct(savedProduct);
        item.setQuantity(10);
        item.setUnitCost(new BigDecimal("75.50"));

        // Act
        StockEntryItem savedItem = stockEntryItemRepository.saveAndFlush(item);

        entityManager.clear();

        StockEntryItem retrievedItem = stockEntryItemRepository
            .findById(savedItem.getId())
            .orElse(null);

        StockEntry retrievedStockEntry = stockEntryRepository
            .findById(savedStockEntry.getId())
            .orElse(null);

        // Assert
        assertNotNull(retrievedItem);
        assertNotNull(retrievedStockEntry);

        assertNotNull(retrievedItem.getStockEntry());
        assertNotNull(retrievedItem.getProduct());

        assertEquals(savedStockEntry.getId(), retrievedItem.getStockEntry().getId());
        assertEquals(savedProduct.getId(), retrievedItem.getProduct().getId());

        assertEquals(10, retrievedItem.getQuantity());
        assertEquals(new BigDecimal("75.50"), retrievedItem.getUnitCost());

        assertEquals(1, retrievedStockEntry.getItems().size());
        assertEquals(savedItem.getId(), retrievedStockEntry.getItems().get(0).getId());
    }


    @Test
    @Transactional
    void orderShouldBePersistedWithCustomerRelationship() {
        // Arrange
        Customer customer = new Customer();
        customer.setName("Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        // Act
        Order savedOrder = orderRepository.saveAndFlush(order);

        entityManager.clear();

        Order retrievedOrder = orderRepository
            .findById(savedOrder.getId())
            .orElse(null);

        Customer retrievedCustomer = customerRepository
            .findById(savedCustomer.getId())
            .orElse(null);

        // Assert
        assertNotNull(retrievedOrder);
        assertNotNull(retrievedCustomer);
        assertNotNull(retrievedOrder.getCustomer());

        assertEquals(savedCustomer.getId(), retrievedOrder.getCustomer().getId());

        assertEquals(1, retrievedCustomer.getOrders().size());
        assertEquals(savedOrder.getId(), retrievedCustomer.getOrders().get(0).getId());

        assertEquals(OrderStatus.PENDING, retrievedOrder.getStatus());
        assertEquals(new BigDecimal("0.00"), retrievedOrder.getTotalAmount());
    }


    @Test
    @Transactional
    void orderItemShouldBePersistedWithOrderAndProductRelationships() {
        // Arrange
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());
        category.setDescription("Test category");

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Test Product");
        product.setDescription("Product for order testing");
        product.setPrice(new BigDecimal("99.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Customer customer = new Customer();
        customer.setName("Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        Order savedOrder = orderRepository.saveAndFlush(order);

        OrderItem item = new OrderItem();
        item.setOrder(savedOrder);
        item.setProduct(savedProduct);
        item.setQuantity(2);
        item.setUnitPrice(new BigDecimal("99.90"));

        // Act
        OrderItem savedItem = orderItemRepository.saveAndFlush(item);

        entityManager.clear();

        OrderItem retrievedItem = orderItemRepository
            .findById(savedItem.getId())
            .orElse(null);

        Order retrievedOrder = orderRepository
            .findById(savedOrder.getId())
            .orElse(null);

        // Assert
        assertNotNull(retrievedItem);
        assertNotNull(retrievedOrder);

        assertNotNull(retrievedItem.getOrder());
        assertNotNull(retrievedItem.getProduct());

        assertEquals(savedOrder.getId(), retrievedItem.getOrder().getId());
        assertEquals(savedProduct.getId(), retrievedItem.getProduct().getId());

        assertEquals(2, retrievedItem.getQuantity());
        assertEquals(new BigDecimal("99.90"), retrievedItem.getUnitPrice());

        assertEquals(1, retrievedOrder.getItems().size());
        assertEquals(savedItem.getId(), retrievedOrder.getItems().get(0).getId());
    }


    @Test
    @Transactional
    void customerShouldBeFoundByEmail() {
        Customer customer = new Customer();
        customer.setName("Repository Test");
        customer.setEmail("repository-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        customerRepository.saveAndFlush(customer);

        Optional<Customer> result = customerRepository.findByEmail(customer.getEmail());

        assertTrue(result.isPresent());
        assertEquals(customer.getEmail(), result.get().getEmail());
    }

    @Test
    @Transactional
    void customerEmailExistenceShouldBeChecked() {
        Customer customer = new Customer();
        customer.setName("Repository Test");
        customer.setEmail("repository-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        customerRepository.saveAndFlush(customer);

        assertTrue(customerRepository.existsByEmail(customer.getEmail()));
        assertFalse(customerRepository.existsByEmail("nonexistent@test.com"));
    }


    @Test
    @Transactional
    void productShouldBeFoundBySku() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        productRepository.saveAndFlush(product);

        Optional<Product> result = productRepository.findBySku(product.getSku());

        assertTrue(result.isPresent());
        assertEquals(product.getSku(), result.get().getSku());
    }

    @Test
    @Transactional
    void productSkuExistenceShouldBeChecked() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        productRepository.saveAndFlush(product);

        assertTrue(productRepository.existsBySku(product.getSku()));
        assertFalse(productRepository.existsBySku("NONEXISTENT-SKU"));
    }

    @Test
    @Transactional
    void productsShouldBeFoundByCategoryId() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        productRepository.saveAndFlush(product);

        List<Product> result = productRepository.findByCategoryId(savedCategory.getId());

        assertEquals(1, result.size());
        assertEquals(product.getSku(), result.get(0).getSku());
    }


    @Test
    @Transactional
    void stockEntriesShouldBeFoundBySupplierId() {
        Supplier supplier = new Supplier();
        supplier.setName("Repository Test Supplier");
        supplier.setPhone("21999999999");

        Supplier savedSupplier = supplierRepository.saveAndFlush(supplier);

        StockEntry stockEntry = new StockEntry();
        stockEntry.setSupplier(savedSupplier);

        stockEntryRepository.saveAndFlush(stockEntry);

        List<StockEntry> result =
            stockEntryRepository.findBySupplierId(savedSupplier.getId());

        assertEquals(1, result.size());
        assertEquals(savedSupplier.getId(), result.get(0).getSupplier().getId());
    }


    @Test
    @Transactional
    void stockEntryItemsShouldBeFoundByStockEntryId() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Supplier supplier = new Supplier();
        supplier.setName("Repository Test Supplier");
        supplier.setPhone("21999999999");

        Supplier savedSupplier = supplierRepository.saveAndFlush(supplier);

        StockEntry stockEntry = new StockEntry();
        stockEntry.setSupplier(savedSupplier);

        StockEntry savedStockEntry = stockEntryRepository.saveAndFlush(stockEntry);

        StockEntryItem item = new StockEntryItem();
        item.setStockEntry(savedStockEntry);
        item.setProduct(savedProduct);
        item.setQuantity(10);
        item.setUnitCost(new BigDecimal("25.00"));

        stockEntryItemRepository.saveAndFlush(item);

        List<StockEntryItem> result =
            stockEntryItemRepository.findByStockEntryId(savedStockEntry.getId());

        assertEquals(1, result.size());
        assertEquals(savedProduct.getId(), result.get(0).getProduct().getId());
    }

    @Test
    @Transactional
    void stockEntryItemsShouldBeFoundByProductId() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Supplier supplier = new Supplier();
        supplier.setName("Repository Test Supplier");
        supplier.setPhone("21999999999");

        Supplier savedSupplier = supplierRepository.saveAndFlush(supplier);

        StockEntry stockEntry = new StockEntry();
        stockEntry.setSupplier(savedSupplier);

        StockEntry savedStockEntry = stockEntryRepository.saveAndFlush(stockEntry);

        StockEntryItem item = new StockEntryItem();
        item.setStockEntry(savedStockEntry);
        item.setProduct(savedProduct);
        item.setQuantity(10);
        item.setUnitCost(new BigDecimal("25.00"));

        stockEntryItemRepository.saveAndFlush(item);

        List<StockEntryItem> result =
            stockEntryItemRepository.findByProductId(savedProduct.getId());

        assertEquals(1, result.size());
        assertEquals(savedStockEntry.getId(), result.get(0).getStockEntry().getId());
    }


    @Test
    @Transactional
    void ordersShouldBeFoundByCustomerId() {
        Customer customer = new Customer();
        customer.setName("Repository Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        orderRepository.saveAndFlush(order);

        List<Order> result = orderRepository.findByCustomerId(savedCustomer.getId());

        assertEquals(1, result.size());
        assertEquals(savedCustomer.getId(), result.get(0).getCustomer().getId());
    }

    @Test
    @Transactional
    void ordersShouldBeFoundByStatus() {
        Customer customer = new Customer();
        customer.setName("Repository Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        orderRepository.saveAndFlush(order);

        List<Order> result = orderRepository.findByStatus(OrderStatus.PENDING);

        assertTrue(result.stream().anyMatch(
            foundOrder -> foundOrder.getId().equals(order.getId())
        ));
    }


    @Test
    @Transactional
    void orderItemsShouldBeFoundByOrderId() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Customer customer = new Customer();
        customer.setName("Repository Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        Order savedOrder = orderRepository.saveAndFlush(order);

        OrderItem item = new OrderItem();
        item.setOrder(savedOrder);
        item.setProduct(savedProduct);
        item.setQuantity(2);
        item.setUnitPrice(new BigDecimal("49.90"));

        orderItemRepository.saveAndFlush(item);

        List<OrderItem> result = orderItemRepository.findByOrderId(savedOrder.getId());

        assertEquals(1, result.size());
        assertEquals(savedProduct.getId(), result.get(0).getProduct().getId());
    }

    @Test
    @Transactional
    void orderItemsShouldBeFoundByProductId() {
        Category category = new Category();
        category.setName("Category " + UUID.randomUUID());

        Category savedCategory = categoryRepository.saveAndFlush(category);

        Product product = new Product();
        product.setCategory(savedCategory);
        product.setSku("SKU-" + UUID.randomUUID());
        product.setName("Repository Test Product");
        product.setPrice(new BigDecimal("49.90"));

        Product savedProduct = productRepository.saveAndFlush(product);

        Customer customer = new Customer();
        customer.setName("Repository Test Customer");
        customer.setEmail("customer-" + UUID.randomUUID() + "@test.com");
        customer.setPasswordHash("test-password-hash");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setShippingPostalCode("24400000");
        order.setShippingStreet("Test Street");
        order.setShippingNumber("100");
        order.setShippingNeighborhood("Test Neighborhood");
        order.setShippingCity("São Gonçalo");
        order.setShippingState("RJ");

        Order savedOrder = orderRepository.saveAndFlush(order);

        OrderItem item = new OrderItem();
        item.setOrder(savedOrder);
        item.setProduct(savedProduct);
        item.setQuantity(2);
        item.setUnitPrice(new BigDecimal("49.90"));

        orderItemRepository.saveAndFlush(item);

        List<OrderItem> result = orderItemRepository.findByProductId(savedProduct.getId());

        assertEquals(1, result.size());
        assertEquals(savedOrder.getId(), result.get(0).getOrder().getId());
    }


}
