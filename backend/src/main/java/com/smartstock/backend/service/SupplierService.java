
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.SupplierRequest;
import com.smartstock.backend.dto.response.SupplierResponse;
import com.smartstock.backend.entity.Supplier;
import com.smartstock.backend.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.smartstock.backend.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @Transactional
    public SupplierResponse create(SupplierRequest request) {
        Supplier supplier = new Supplier();

        supplier.setName(request.name());
        supplier.setPhone(request.phone());

        Supplier savedSupplier = supplierRepository.save(supplier);

        return toResponse(savedSupplier);
    }

    @Transactional(readOnly = true)
    public SupplierResponse findById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Supplier not found"));

        return toResponse(supplier);
    }

    @Transactional(readOnly = true)
    public List<SupplierResponse> findAll() {
        return supplierRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    private SupplierResponse toResponse(Supplier supplier) {
        return new SupplierResponse(
            supplier.getId(),
            supplier.getName(),
            supplier.getPhone(),
            supplier.getCreatedAt()
        );
    }
}
