package com.example.productcatalog.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.productcatalog.model.Category;
import com.example.productcatalog.repository.CategoryRepository;

@Service
public class CategoryService {
    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
