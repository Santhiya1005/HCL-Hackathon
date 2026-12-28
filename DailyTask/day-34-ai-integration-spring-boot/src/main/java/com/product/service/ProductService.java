package com.product.service;

import com.product.dto.ProductRequest;
import com.product.dto.ProductResponse;
import com.product.model.Product;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(3);

    public ProductService() {
        products.add(new Product(1, "Laptop", "Electronics", 55000));
        products.add(new Product(2, "Mobile", "Electronics", 25000));
        products.add(new Product(3, "Keyboard", "Accessories", 1500));
    }

    // Get all products or filter by category
    public List<ProductResponse> getAllProducts(String category) {

        return products.stream()
                .filter(product -> category == null ||
                        product.getCategory().equalsIgnoreCase(category))
                .map(this::convertToResponse)
                .toList();
    }

    // Get product by ID
    public ProductResponse getProductById(int id) {

        Product product = findProduct(id);
        return convertToResponse(product);
    }

    // Search products by name
    public List<ProductResponse> searchProducts(String name) {

        return products.stream()
                .filter(product -> product.getName()
                        .toLowerCase()
                        .contains(name.toLowerCase()))
                .map(this::convertToResponse)
                .toList();
    }

    // Create product
    public ProductResponse createProduct(ProductRequest request) {

        int id = idGenerator.incrementAndGet();

        Product product = new Product(
                id,
                request.name(),
                request.category(),
                request.price()
        );

        products.add(product);

        return convertToResponse(product);
    }

    // Update product
    public ProductResponse updateProduct(int id, ProductRequest request) {

        Product product = findProduct(id);

        product.setName(request.name());
        product.setCategory(request.category());
        product.setPrice(request.price());

        return convertToResponse(product);
    }

    // Delete product
    public void deleteProduct(int id) {

        Product product = findProduct(id);
        products.remove(product);
    }

    // Find product or throw exception
    private Product findProduct(int id) {

        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Product not found with ID: " + id));
    }

    // Convert entity to response DTO
    private ProductResponse convertToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice()
        );
    }
}
