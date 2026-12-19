
package com.smartstock.backend.controller;

import com.smartstock.backend.dto.request.SupplierRequest;
import com.smartstock.backend.dto.response.SupplierResponse;
import com.smartstock.backend.service.SupplierService;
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

@WebMvcTest(SupplierController.class)
class SupplierControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SupplierService supplierService;

    private String toJson(Object object) throws Exception {
        return new com.fasterxml.jackson.databind.ObjectMapper()
            .writeValueAsString(object);
    }

    @Test
    void shouldCreateSupplier() throws Exception {
        SupplierRequest request = new SupplierRequest(
            "Tech Supplies",
            "21999999999"
        );

        SupplierResponse response = new SupplierResponse(
            1L,
            "Tech Supplies",
            "21999999999",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(supplierService.create(any(SupplierRequest.class)))
            .thenReturn(response);

        mockMvc.perform(post("/api/suppliers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Tech Supplies"))
            .andExpect(jsonPath("$.phone").value("21999999999"));
    }

    @Test
    void shouldFindSupplierById() throws Exception {
        SupplierResponse response = new SupplierResponse(
            1L,
            "Tech Supplies",
            "21999999999",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(supplierService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/suppliers/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Tech Supplies"));
    }

    @Test
    void shouldListSuppliers() throws Exception {
        SupplierResponse response = new SupplierResponse(
            1L,
            "Tech Supplies",
            "21999999999",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(supplierService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/suppliers"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("Tech Supplies"));
    }

    @Test
    void shouldRejectSupplierWithBlankName() throws Exception {
        String invalidRequest = """
                {
                    "name": "",
                    "phone": "21999999999"
                }
                """;

        mockMvc.perform(post("/api/suppliers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.validationErrors.name")
                .value("Supplier name is required"));
    }
}
