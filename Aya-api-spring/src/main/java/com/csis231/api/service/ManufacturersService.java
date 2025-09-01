package com.csis231.api.service;

import com.csis231.api.exception.ResourceNotFoundException;
import com.csis231.api.model.Manufacturers;
import com.csis231.api.repository.ManufacturersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ManufacturersService {

    private final ManufacturersRepository manufacturersRepository;

    @Autowired
    public ManufacturersService(ManufacturersRepository manufacturersRepository) {
        this.manufacturersRepository = manufacturersRepository;
    }

    public List<Manufacturers> getAllManufacturerss() {
        return manufacturersRepository.findAll();
    }

    public Manufacturers getManufacturersById(Long id) {
        return manufacturersRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Manufacturers not found"));
    }

    public Manufacturers createManufacturers(Manufacturers manufacturers) {
        return manufacturersRepository.save(manufacturers);
    }

    // Update and delete methods would need to be customized based on the fields of the Manufacturers class
}