package com.example.productcatalog.config;

import java.util.Arrays;


import org.springframework.stereotype.Component;

import com.example.productcatalog.model.Category;
import com.example.productcatalog.model.Product;
import com.example.productcatalog.repository.CategoryRepository;
import com.example.productcatalog.repository.ProductRepository;

@Component
public class DataSeeder implements org.springframework.boot.CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Seed initial data if necessary
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // Create categories
        Category electronics = new Category();
        electronics.setName("Electronics");
       // categoryRepository.save(electronics);

        Category clothing = new Category();
        clothing.setName("Clothing");
       // categoryRepository.save(clothing);

        Category home = new Category();
        home.setName("Home");
        categoryRepository.save(home);

        categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));

        // Create products 
        Product phone = new Product();
        phone.setName("Smart Phone");
        phone.setDescription("Latest model smartphone with advanced features");
        phone.setImageUrl("https://placehold.co/600x400");
        phone.setPrice(699.99);
        phone.setCategory(electronics);

        

       Product jacket = new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm winter jacket for cold weather");
        jacket.setImageUrl("https://placehold.co/600x400");
        jacket.setPrice(89.99);
        jacket.setCategory(electronics);

        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setDescription("High-performance laptop for work and entertainment");
        laptop.setImageUrl("https://placehold.co/600x400");
        laptop.setPrice(1299.99);
        laptop.setCategory(clothing);

        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("High-speed blender for smoothies and more");
        blender.setImageUrl("https://placehold.co/600x400");
        blender.setPrice(39.99);
        blender.setCategory(home);

        productRepository.saveAll(Arrays.asList(phone, jacket, laptop,blender));
        categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));
    }
    
}
