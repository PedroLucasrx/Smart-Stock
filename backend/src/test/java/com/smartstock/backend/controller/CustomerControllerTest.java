
package com.smartstock.backend.controller;

import com.smartstock.backend.dto.request.CustomerRequest;
import com.smartstock.backend.dto.response.CustomerResponse;
import com.smartstock.backend.service.CustomerService;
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

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService customerService;

    private String toJson(Object object) throws Exception {
        return new com.fasterxml.jackson.databind.ObjectMapper()
            .writeValueAsString(object);
    }

    @Test
    void shouldCreateCustomer() throws Exception {
        CustomerRequest request = new CustomerRequest(
            "John Doe",
            "john.doe@email.com",
            "password123",
            "21999999999",
            "24400000",
            "Main Street",
            "100",
            "Apartment 101",
            "Centro",
            "Niteroi",
            "RJ"
        );

        CustomerResponse response = new CustomerResponse(
            1L,
            "John Doe",
            "john.doe@email.com",
            "21999999999",
            "24400000",
            "Main Street",
            "100",
            "Apartment 101",
            "Centro",
            "Niteroi",
            "RJ",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(customerService.create(any(CustomerRequest.class)))
            .thenReturn(response);

        mockMvc.perform(post("/api/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(toJson(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("John Doe"))
            .andExpect(jsonPath("$.email").value("john.doe@email.com"))
            .andExpect(jsonPath("$.passwordHash").doesNotExist());
    }

    @Test
    void shouldFindCustomerById() throws Exception {
        CustomerResponse response = new CustomerResponse(
            1L,
            "John Doe",
            "john.doe@email.com",
            "21999999999",
            "24400000",
            "Main Street",
            "100",
            "Apartment 101",
            "Centro",
            "Niteroi",
            "RJ",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(customerService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/customers/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("John Doe"))
            .andExpect(jsonPath("$.email").value("john.doe@email.com"));
    }

    @Test
    void shouldListCustomers() throws Exception {
        CustomerResponse response = new CustomerResponse(
            1L,
            "John Doe",
            "john.doe@email.com",
            "21999999999",
            "24400000",
            "Main Street",
            "100",
            "Apartment 101",
            "Centro",
            "Niteroi",
            "RJ",
            OffsetDateTime.parse("2026-12-19T10:00:00-03:00")
        );

        when(customerService.findAll()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/customers"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("John Doe"))
            .andExpect(jsonPath("$[0].email").value("john.doe@email.com"));
    }

    @Test
    void shouldRejectCustomerWithInvalidEmail() throws Exception {
        String invalidRequest = """
                {
                    "name": "John Doe",
                    "email": "invalid-email",
                    "password": "password123",
                    "phone": "21999999999",
                    "postalCode": "24400000",
                    "street": "Main Street",
                    "number": "100",
                    "complement": "Apartment 101",
                    "neighborhood": "Centro",
                    "city": "Niteroi",
                    "state": "RJ"
                }
                """;

        mockMvc.perform(post("/api/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.validationErrors.email")
                .value("Invalid email format"));
    }
}
