
package com.smartstock.backend.controller;


import com.smartstock.backend.dto.request.CategoryRequest;
import com.smartstock.backend.dto.response.CategoryResponse;
import com.smartstock.backend.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;



    @MockitoBean
    private CategoryService categoryService;

    private String toJson(Object object) throws Exception {
        return new com.fasterxml.jackson.databind.ObjectMapper()
            .writeValueAsString(object);
    }

    @Test
    void shouldCreateCategory() throws Exception {
        CategoryRequest request = new CategoryRequest(
            "Electronics",
            "Electronic products"
        );

        CategoryResponse response = new CategoryResponse(
            1L,
            "Electronics",
            "Electronic products",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(categoryService.create(any(CategoryRequest.class)))
            .thenReturn(response);

        mockMvc.perform(post("/api/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Electronics"))
            .andExpect(jsonPath("$.description").value("Electronic products"));
    }

    @Test
    void shouldFindCategoryById() throws Exception {
        CategoryResponse response = new CategoryResponse(
            1L,
            "Electronics",
            "Electronic products",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(categoryService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/categories/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void shouldListCategories() throws Exception {
        CategoryResponse response = new CategoryResponse(
            1L,
            "Electronics",
            "Electronic products",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(categoryService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/categories"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("Electronics"));
    }

    @Test
    void shouldRejectCategoryWithBlankName() throws Exception {
        String invalidRequest = """
                {
                    "name": "",
                    "description": "Electronic products"
                }
                """;

        mockMvc.perform(post("/api/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.validationErrors.name")
                .value("Category name is required"));
    }
}
