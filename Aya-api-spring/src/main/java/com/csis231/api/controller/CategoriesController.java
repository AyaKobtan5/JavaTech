package com.csis231.api.controller;

import com.csis231.api.model.Categories;
import com.csis231.api.service.CategoriesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/categoriess")
public class CategoriesController {

    private final CategoriesService categoriesService;

    public CategoriesController(CategoriesService categoriesService) {
        this.categoriesService = categoriesService;
    }

    @GetMapping
    public List<Categories> getAllCategoriess() {
        return categoriesService.getAllCategoriess();
    }

    @PostMapping
    public ResponseEntity<Categories> createCategories(@Valid @RequestBody Categories categories) {
        Categories savedCategories = categoriesService.createCategories(categories);
        return new ResponseEntity<Categories>(savedCategories, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categories> getCategoriesById(@PathVariable Long id) {
        return ResponseEntity.ok(categoriesService.getCategoriesById(id));
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<Object> updateCategories(@PathVariable Long id, @Valid @RequestBody Categories categoriesDetails, BindingResult result) {
//        if (result.hasErrors()) {
//            return ResponseEntity.badRequest().body("Invalid categories data");
//        }
//        Categories updatedCategories = categoriesService.updateCategories(id, categoriesDetails);
//        return ResponseEntity.ok(updatedCategories);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteCategories(@PathVariable Long id) {
//        categoriesService.deleteCategories(id);
//        return ResponseEntity.noContent().build();
//    }
}