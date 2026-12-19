
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.ProductRequest;
import com.smartstock.backend.dto.response.ProductResponse;
import com.smartstock.backend.entity.Category;
import com.smartstock.backend.entity.Product;
import com.smartstock.backend.exception.ResourceNotFoundException;
import com.smartstock.backend.repository.CategoryRepository;
import com.smartstock.backend.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProductSuccessfully() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        ProductRequest request = new ProductRequest(
            1L,
            "SKU-001",
            "Test Product",
            "Product description",
            new BigDecimal("99.90")
        );

        Product savedProduct = createProduct(1L, category);

        when(categoryRepository.findById(1L))
            .thenReturn(Optional.of(category));

        when(productRepository.save(any(Product.class)))
            .thenReturn(savedProduct);

        ProductResponse response = productService.create(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals(1L, response.categoryId());
        assertEquals("SKU-001", response.sku());
        assertEquals("Test Product", response.name());
        assertEquals("Product description", response.description());
        assertEquals(new BigDecimal("99.90"), response.price());

        verify(categoryRepository).findById(1L);
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldThrowExceptionWhenCategoryDoesNotExist() {
        ProductRequest request = new ProductRequest(
            999L,
            "SKU-001",
            "Test Product",
            "Product description",
            new BigDecimal("99.90")
        );

        when(categoryRepository.findById(999L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> productService.create(request)
        );

        verify(categoryRepository).findById(999L);
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    void shouldFindProductByIdSuccessfully() {
        Category category = new Category();
        category.setId(1L);

        Product product = createProduct(1L, category);

        when(productRepository.findById(1L))
            .thenReturn(Optional.of(product));

        ProductResponse response = productService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals(1L, response.categoryId());
        assertEquals("SKU-001", response.sku());
        assertEquals("Test Product", response.name());

        verify(productRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        when(productRepository.findById(999L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> productService.findById(999L)
        );

        verify(productRepository).findById(999L);
    }

    @Test
    void shouldFindAllProductsSuccessfully() {
        Category category = new Category();
        category.setId(1L);

        Product firstProduct = createProduct(1L, category);

        Product secondProduct = createProduct(2L, category);
        secondProduct.setSku("SKU-002");
        secondProduct.setName("Another Product");

        when(productRepository.findAll())
            .thenReturn(List.of(firstProduct, secondProduct));

        List<ProductResponse> response = productService.findAll();

        assertEquals(2, response.size());
        assertEquals("SKU-001", response.get(0).sku());
        assertEquals("SKU-002", response.get(1).sku());

        verify(productRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsExist() {
        when(productRepository.findAll())
            .thenReturn(List.of());

        List<ProductResponse> response = productService.findAll();

        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(productRepository).findAll();
    }

    private Product createProduct(Long id, Category category) {
        Product product = new Product();
        product.setId(id);
        product.setCategory(category);
        product.setSku("SKU-001");
        product.setName("Test Product");
        product.setDescription("Product description");
        product.setPrice(new BigDecimal("99.90"));
        product.setQuantityOnHand(0);
        product.setQuantityReserved(0);
        product.setActive(true);

        return product;
    }
}
