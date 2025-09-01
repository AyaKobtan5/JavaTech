package com.csis231.api.service;

import com.csis231.api.exception.ResourceNotFoundException;
import com.csis231.api.model.Customers;
import com.csis231.api.repository.CustomersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CustomersService {

    private final CustomersRepository customersRepository;

    @Autowired
    public CustomersService(CustomersRepository customersRepository) {
        this.customersRepository = customersRepository;
    }

    public List<Customers> getAllCustomerss() {
        return customersRepository.findAll();
    }

    public Customers getCustomersById(Long id) {
        return customersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customers not found"));
    }

    public Customers createCustomers(Customers customers) {
        return customersRepository.save(customers);
    }

    // Update and delete methods would need to be customized based on the fields of the Customers class
}