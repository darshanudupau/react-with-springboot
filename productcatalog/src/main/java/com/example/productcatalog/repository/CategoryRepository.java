package com.example.productcatalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.productcatalog.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
}
