package com.inventory.catalog.controller;

import com.inventory.catalog.entity.Product;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.inventory.catalog.service.ProductService;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    @PostMapping
    public Product addProduct(@Valid @RequestBody Product product){
        return productService.addProduct(product);
    }
    @GetMapping
    public List<Product> getAllProduct(){
        return productService.getAllProducts();
    }
    @GetMapping("/{productId}")
    public Product getProductById(@PathVariable Long productId){
        return productService.getProductById(productId);
    }
    @GetMapping("/deleted")
    public List<Product> getRecentlyDeleted(){
        return productService.getRecentlyDeleted();
    }
    @PutMapping("/{productId}")
    public Product updateProduct(@PathVariable Long productId,@Valid @RequestBody Product product){
        return productService.updateProduct(productId,product);
    }
    @DeleteMapping("/{productId}")
    public Product deleteProduct(@PathVariable Long productId){
        return productService.deleteProduct(productId);
    }
    @DeleteMapping("/force/{productId}")
    public String forceDeleteProduct(@PathVariable Long productId){
        productService.forceDeleteProduct(productId);
        return "The product is deleted i won't appear in history.";
    }
    @GetMapping("/restore/{productId}")
    public Product restoreProduct(@PathVariable Long productId){
        return productService.restoreProduct(productId);
    }
}
