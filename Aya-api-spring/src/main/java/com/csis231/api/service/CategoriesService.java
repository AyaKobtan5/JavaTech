package com.csis231.api.service;

import com.csis231.api.exception.ResourceNotFoundException;
import com.csis231.api.model.Categories;
import com.csis231.api.repository.CategoriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CategoriesService {

    private final CategoriesRepository categoriesRepository;

    @Autowired
    public CategoriesService(CategoriesRepository categoriesRepository) {
        this.categoriesRepository = categoriesRepository;
    }

    public List<Categories> getAllCategoriess() {
        return categoriesRepository.findAll();
    }

    public Categories getCategoriesById(Long id) {
        return categoriesRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Categories not found"));
    }

    public Categories createCategories(Categories categories) {
        return categoriesRepository.save(categories);
    }

    // Update and delete methods would need to be customized based on the fields of the Categories class
}