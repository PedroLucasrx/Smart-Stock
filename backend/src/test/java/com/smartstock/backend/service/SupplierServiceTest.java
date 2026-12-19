
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.SupplierRequest;
import com.smartstock.backend.dto.response.SupplierResponse;
import com.smartstock.backend.entity.Supplier;
import com.smartstock.backend.exception.ResourceNotFoundException;
import com.smartstock.backend.repository.SupplierRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SupplierServiceTest {

    @Mock
    private SupplierRepository supplierRepository;

    @InjectMocks
    private SupplierService supplierService;

    @Test
    void shouldCreateSupplierSuccessfully() {
        SupplierRequest request = new SupplierRequest(
            "Test Supplier",
            "21999999999"
        );

        Supplier savedSupplier = new Supplier();
        savedSupplier.setId(1L);
        savedSupplier.setName(request.name());
        savedSupplier.setPhone(request.phone());

        when(supplierRepository.save(any(Supplier.class)))
            .thenReturn(savedSupplier);

        SupplierResponse response = supplierService.create(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Test Supplier", response.name());
        assertEquals("21999999999", response.phone());

        verify(supplierRepository).save(any(Supplier.class));
    }

    @Test
    void shouldFindSupplierByIdSuccessfully() {
        Supplier supplier = new Supplier();
        supplier.setId(1L);
        supplier.setName("Test Supplier");
        supplier.setPhone("21999999999");

        when(supplierRepository.findById(1L))
            .thenReturn(Optional.of(supplier));

        SupplierResponse response = supplierService.findById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Test Supplier", response.name());
        assertEquals("21999999999", response.phone());

        verify(supplierRepository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenSupplierDoesNotExist() {
        when(supplierRepository.findById(999L))
            .thenReturn(Optional.empty());

        assertThrows(
            ResourceNotFoundException.class,
            () -> supplierService.findById(999L)
        );

        verify(supplierRepository).findById(999L);
    }

    @Test
    void shouldFindAllSuppliersSuccessfully() {
        Supplier firstSupplier = new Supplier();
        firstSupplier.setId(1L);
        firstSupplier.setName("Supplier A");
        firstSupplier.setPhone("21999999999");

        Supplier secondSupplier = new Supplier();
        secondSupplier.setId(2L);
        secondSupplier.setName("Supplier B");
        secondSupplier.setPhone("21888888888");

        when(supplierRepository.findAll())
            .thenReturn(List.of(firstSupplier, secondSupplier));

        List<SupplierResponse> response = supplierService.findAll();

        assertEquals(2, response.size());
        assertEquals("Supplier A", response.get(0).name());
        assertEquals("Supplier B", response.get(1).name());

        verify(supplierRepository).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoSuppliersExist() {
        when(supplierRepository.findAll())
            .thenReturn(List.of());

        List<SupplierResponse> response = supplierService.findAll();

        assertNotNull(response);
        assertTrue(response.isEmpty());

        verify(supplierRepository).findAll();
    }
}
