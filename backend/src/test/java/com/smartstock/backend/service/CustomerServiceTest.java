
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.CustomerRequest;
import com.smartstock.backend.dto.response.CustomerResponse;
import com.smartstock.backend.entity.Customer;
import com.smartstock.backend.exception.ResourceNotFoundException;
import com.smartstock.backend.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldCreateCustomerSuccessfully() {
        CustomerRequest request = createRequest();

        Customer savedCustomer = createCustomer(1L);

        when(passwordEncoder.encode("password123"))
            .thenReturn("bcrypt-hashed-password");

        when(customerRepository.save(any(Customer.class)))
            .thenReturn(savedCustomer);

        CustomerResponse response = customerService.create(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Test Customer", response.name());
        assertEquals("customer@test.com", response.email());
        assertEquals("21999999999", response.phone());

        verify(passwordEncoder).encode("password123");
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void shouldStoreEncodedPasswordInsteadOfOriginalPassword() {
        CustomerRequest request = createRequest();

        when(passwordEncoder.encode("password123"))
            .thenReturn("bcrypt-hashed-password");

        when(customerRepository.save(any(Customer.class)))
            .thenAnswer(invocation -> {
                Customer customer = invocation.getArgument(0);

                assertEquals(
                    "bcrypt-hashed-password",
                    customer.getPasswordHash()
                );

                assertNotEquals(
                    request.password(),
                    customer.getPasswordHash()
                );

                return customer;
            });

        customerService.create(request);

        verify(passwordEncoder).encode(request.password());
    }

    @Test
    void shouldFindCustomerByIdSuccessfully() {
        Customer customer = createCustomer(1L);

        when(customerRepository.findById(1L))
            .thenReturn(Optional.of(customer));

        CustomerResponse response = customerService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Test Customer", response.name());
        assertEquals("customer@test.com", response.email());

        verify(customerRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCustomerDoesNotExist() {
        when(customerRepository.findById(999L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> customerService.findById(999L)
        );

        verify(customerRepository).findById(999L);
    }

    @Test
    void shouldFindAllCustomersSuccessfully() {
        Customer firstCustomer = createCustomer(1L);

        Customer secondCustomer = createCustomer(2L);
        secondCustomer.setName("Another Customer");
        secondCustomer.setEmail("another@test.com");

        when(customerRepository.findAll())
            .thenReturn(List.of(firstCustomer, secondCustomer));

        List<CustomerResponse> response = customerService.findAll();

        assertEquals(2, response.size());
        assertEquals("Test Customer", response.get(0).name());
        assertEquals("Another Customer", response.get(1).name());

        verify(customerRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoCustomersExist() {
        when(customerRepository.findAll())
            .thenReturn(List.of());

        List<CustomerResponse> response = customerService.findAll();

        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(customerRepository).findAll();
    }

    private CustomerRequest createRequest() {
        return new CustomerRequest(
            "Test Customer",
            "customer@test.com",
            "password123",
            "21999999999",
            "24400000",
            "Test Street",
            "100",
            "Apartment 10",
            "Test Neighborhood",
            "São Gonçalo",
            "RJ"
        );
    }

    private Customer createCustomer(Long id) {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName("Test Customer");
        customer.setEmail("customer@test.com");
        customer.setPasswordHash("bcrypt-hashed-password");
        customer.setPhone("21999999999");
        customer.setPostalCode("24400000");
        customer.setStreet("Test Street");
        customer.setNumber("100");
        customer.setComplement("Apartment 10");
        customer.setNeighborhood("Test Neighborhood");
        customer.setCity("São Gonçalo");
        customer.setState("RJ");

        return customer;
    }
}
