package com.inventory.catalog.repository;
import com.inventory.catalog.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long>{
    List<Product> findByIsDeletedFalse();
    Optional<Product> findByProductIdAndIsDeletedFalse(Long productId);
    List<Product> findByIsDeletedTrue();
    Optional<Product> findByProductId(Long productId);
    boolean existsByCategoryId(Long categoryId);

}
