package com.csis231.api.controller;

import com.csis231.api.model.Customers;
import com.csis231.api.service.CustomersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/customerss")
public class CustomersController {

    private final CustomersService customersService;

    public CustomersController(CustomersService customersService) {
        this.customersService = customersService;
    }

    @GetMapping
    public List<Customers> getAllCustomerss() {
        return customersService.getAllCustomerss();
    }

    @PostMapping
    public ResponseEntity<Customers> createCustomers(@Valid @RequestBody Customers customers) {
        Customers savedCustomers = customersService.createCustomers(customers);
        return new ResponseEntity<Customers>(savedCustomers, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customers> getCustomersById(@PathVariable Long id) {
        return ResponseEntity.ok(customersService.getCustomersById(id));
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Object> updateCustomers(@PathVariable Long id, @Valid @RequestBody Customers customersDetails, BindingResult result) {
//        if (result.hasErrors()) {
//            return ResponseEntity.badRequest().body("Invalid customers data");
//        }
//        Customers updatedCustomers = customersService.updateCustomers(id, customersDetails);
//        return ResponseEntity.ok(updatedCustomers);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteCustomers(@PathVariable Long id) {
//        customersService.deleteCustomers(id);
//        return ResponseEntity.noContent().build();
//    }
}