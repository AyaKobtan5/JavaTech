package com.csis231.api.controller;

import com.csis231.api.model.Manufacturers;
import com.csis231.api.service.ManufacturersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/manufacturerss")
public class ManufacturersController {

    private final ManufacturersService manufacturersService;

    public ManufacturersController(ManufacturersService manufacturersService) {
        this.manufacturersService = manufacturersService;
    }

    @GetMapping
    public List<Manufacturers> getAllManufacturerss() {
        return manufacturersService.getAllManufacturerss();
    }

    @PostMapping
    public ResponseEntity<Manufacturers> createManufacturers(@Valid @RequestBody Manufacturers manufacturers) {
        Manufacturers savedManufacturers = manufacturersService.createManufacturers(manufacturers);
        return new ResponseEntity<Manufacturers>(savedManufacturers, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Manufacturers> getManufacturersById(@PathVariable Long id) {
        return ResponseEntity.ok(manufacturersService.getManufacturersById(id));
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Object> updateManufacturers(@PathVariable Long id, @Valid @RequestBody Manufacturers manufacturersDetails, BindingResult result) {
//        if (result.hasErrors()) {
//            return ResponseEntity.badRequest().body("Invalid manufacturers data");
//        }
//        Manufacturers updatedManufacturers = manufacturersService.updateManufacturers(id, manufacturersDetails);
//        return ResponseEntity.ok(updatedManufacturers);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteManufacturers(@PathVariable Long id) {
//        manufacturersService.deleteManufacturers(id);
//        return ResponseEntity.noContent().build();
//    }
}