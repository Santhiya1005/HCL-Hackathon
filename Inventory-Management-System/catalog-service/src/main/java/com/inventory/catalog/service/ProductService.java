package com.inventory.catalog.service;
import com.inventory.catalog.entity.Product;
import com.inventory.catalog.exception.ResourceNotFoundException;
import com.inventory.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    public Product addProduct(Product product){
        return productRepository.save(product);
    }
    public List<Product> getAllProducts(){
        return productRepository.findByIsDeletedFalse();
    }
    public Product getProductById(Long productId){
        return productRepository.findByProductIdAndIsDeletedFalse(productId).orElseThrow(()->new ResourceNotFoundException("Product not found" +productId));
    }

    public Product updateProduct(Long productId,Product updatedProduct){
        Product existingProduct=productRepository.findByProductIdAndIsDeletedFalse(productId).orElseThrow(()->new ResourceNotFoundException("Product Not Found"+productId));
        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setCategoryId(updatedProduct.getCategoryId());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        return productRepository.save(existingProduct);
    }

    //soft dlt
    public Product deleteProduct(Long productId){
        Product existingProduct=productRepository.findByProductIdAndIsDeletedFalse(productId).orElseThrow(()->new ResourceNotFoundException("Product Not Found"+productId));
        existingProduct.setIsDeleted(true);
        return productRepository.save(existingProduct);
    }

    //hard dlt
    public void forceDeleteProduct(Long productId){
        Product existingProduct=productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product not found"+productId));
        productRepository.delete(existingProduct);
    }

    public List<Product> getRecentlyDeleted(){
        return productRepository.findByIsDeletedTrue();
    }

    public Product restoreProduct(Long productId){
        Product existingProduct=productRepository.findByProductId(productId).orElseThrow(()->new ResourceNotFoundException("Product not found ID: "+productId));
        if(!existingProduct.getIsDeleted()){
            throw new IllegalStateException("Product is already active");
        }
        existingProduct.setIsDeleted(false);
        return productRepository.save(existingProduct);
    }
}