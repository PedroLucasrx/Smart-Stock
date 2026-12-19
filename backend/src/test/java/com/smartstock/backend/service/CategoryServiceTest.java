
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.CategoryRequest;
import com.smartstock.backend.dto.response.CategoryResponse;
import com.smartstock.backend.entity.Category;
import com.smartstock.backend.exception.ResourceNotFoundException;
import com.smartstock.backend.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void shouldCreateCategorySuccessfully() {
        CategoryRequest request = new CategoryRequest(
            "Electronics",
            "Electronic products"
        );

        Category savedCategory = new Category();
        savedCategory.setId(1L);
        savedCategory.setName(request.name());
        savedCategory.setDescription(request.description());

        when(categoryRepository.save(any(Category.class)))
            .thenReturn(savedCategory);

        CategoryResponse response = categoryService.create(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Electronics", response.name());
        assertEquals("Electronic products", response.description());

        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void shouldFindCategoryByIdSuccessfully() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");
        category.setDescription("Electronic products");

        when(categoryRepository.findById(1L))
            .thenReturn(Optional.of(category));

        CategoryResponse response = categoryService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Electronics", response.name());
        assertEquals("Electronic products", response.description());

        verify(categoryRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCategoryDoesNotExist() {
        when(categoryRepository.findById(999L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> categoryService.findById(999L)
        );

        verify(categoryRepository).findById(999L);
    }

    @Test
    void shouldFindAllCategoriesSuccessfully() {
        Category firstCategory = new Category();
        firstCategory.setId(1L);
        firstCategory.setName("Electronics");
        firstCategory.setDescription("Electronic products");

        Category secondCategory = new Category();
        secondCategory.setId(2L);
        secondCategory.setName("Furniture");
        secondCategory.setDescription("Furniture products");

        when(categoryRepository.findAll())
            .thenReturn(List.of(firstCategory, secondCategory));

        List<CategoryResponse> response = categoryService.findAll();

        assertEquals(2, response.size());

        assertEquals("Electronics", response.get(0).name());
        assertEquals("Furniture", response.get(1).name());

        verify(categoryRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoCategoriesExist() {
        when(categoryRepository.findAll())
            .thenReturn(List.of());

        List<CategoryResponse> response = categoryService.findAll();

        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(categoryRepository).findAll();
    }
}
