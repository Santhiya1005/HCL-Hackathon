
package com.product.controller;

import com.product.model.Product;
import com.product.service.ProductService;
import com.product.config.ProductProperties;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductProperties productProperties;

    @Value("${app.environment}")
    private String environment;

    @Value("${app.message}")
    private String message;

    // Constructor Injection
    public ProductController(
            ProductService productService,
            ProductProperties productProperties) {

        this.productService = productService;
        this.productProperties = productProperties;
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {

        Product product = productService.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }

    // Add a new product
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {

        Product savedProduct = productService.addProduct(product);

        return ResponseEntity.ok(savedProduct);
    }

    // Get application information
    @GetMapping("/info")
    public String getApplicationInfo() {

        return "Application Name: " + productProperties.getName()
                + "\nDefault Category: " + productProperties.getDefaultCategory()
                + "\nMaximum Products: " + productProperties.getMaxProducts();
    }

    // Get active profile environment information
    @GetMapping("/environment")
    public String getEnvironment() {

        return "Environment: " + environment
                + "\nMessage: " + message;
    }
}
