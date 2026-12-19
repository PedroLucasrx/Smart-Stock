
package com.smartstock.backend.controller;

import com.smartstock.backend.dto.request.ProductRequest;
import com.smartstock.backend.dto.response.ProductResponse;
import com.smartstock.backend.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    private String toJson(Object object) throws Exception {
        return new com.fasterxml.jackson.databind.ObjectMapper()
            .writeValueAsString(object);
    }

    @Test
    void shouldCreateProduct() throws Exception {
        ProductRequest request = new ProductRequest(
            1L,
            "SKU-001",
            "Mechanical Keyboard",
            "RGB mechanical keyboard",
            new BigDecimal("299.90")
        );

        ProductResponse response = new ProductResponse(
            1L,
            1L,
            "SKU-001",
            "Mechanical Keyboard",
            "RGB mechanical keyboard",
            new BigDecimal("299.90"),
            0,
            0,
            true,
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00"),
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(productService.create(any(ProductRequest.class)))
            .thenReturn(response);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.sku").value("SKU-001"))
            .andExpect(jsonPath("$.name").value("Mechanical Keyboard"))
            .andExpect(jsonPath("$.price").value(299.90));
    }

    @Test
    void shouldFindProductById() throws Exception {
        ProductResponse response = new ProductResponse(
            1L,
            1L,
            "SKU-001",
            "Mechanical Keyboard",
            "RGB mechanical keyboard",
            new BigDecimal("299.90"),
            0,
            0,
            true,
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00"),
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(productService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/products/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.sku").value("SKU-001"))
            .andExpect(jsonPath("$.name").value("Mechanical Keyboard"));
    }

    @Test
    void shouldListProducts() throws Exception {
        ProductResponse response = new ProductResponse(
            1L,
            1L,
            "SKU-001",
            "Mechanical Keyboard",
            "RGB mechanical keyboard",
            new BigDecimal("299.90"),
            0,
            0,
            true,
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00"),
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(productService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].sku").value("SKU-001"))
            .andExpect(jsonPath("$[0].name").value("Mechanical Keyboard"));
    }

    @Test
    void shouldRejectProductWithBlankName() throws Exception {
        String invalidRequest = """
                {
                    "categoryId": 1,
                    "sku": "SKU-001",
                    "name": "",
                    "description": "RGB mechanical keyboard",
                    "price": 299.90
                }
                """;

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.validationErrors.name")
                .value("Product name is required"));
    }
}
