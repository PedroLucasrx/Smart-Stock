
package com.smartstock.backend.service;

import com.smartstock.backend.dto.request.CustomerRequest;
import com.smartstock.backend.dto.response.CustomerResponse;
import com.smartstock.backend.entity.Customer;
import com.smartstock.backend.repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.smartstock.backend.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(
        CustomerRepository customerRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        Customer customer = new Customer();

        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setPasswordHash(passwordEncoder.encode(request.password()));
        customer.setPhone(request.phone());
        customer.setPostalCode(request.postalCode());
        customer.setStreet(request.street());
        customer.setNumber(request.number());
        customer.setComplement(request.complement());
        customer.setNeighborhood(request.neighborhood());
        customer.setCity(request.city());
        customer.setState(request.state());

        Customer savedCustomer = customerRepository.save(customer);

        return toResponse(savedCustomer);
    }

    @Transactional(readOnly = true)
    public CustomerResponse findById(Long id) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return toResponse(customer);
    }

    @Transactional(readOnly = true)
    public List<CustomerResponse> findAll() {
        return customerRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
            customer.getId(),
            customer.getName(),
            customer.getEmail(),
            customer.getPhone(),
            customer.getPostalCode(),
            customer.getStreet(),
            customer.getNumber(),
            customer.getComplement(),
            customer.getNeighborhood(),
            customer.getCity(),
            customer.getState(),
            customer.getCreatedAt()
        );
    }
}
