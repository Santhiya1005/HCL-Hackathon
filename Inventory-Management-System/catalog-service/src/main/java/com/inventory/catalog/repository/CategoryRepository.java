package com.inventory.catalog.repository;
import com.inventory.catalog.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category,Long>{
    List<Category> findByIsDeletedFalse();
    Optional<Category> findByCategoryIdAndIsDeletedFalse(Long CategoryId);
    Optional<Category> findByCategoryId(Long CategoryId);
    List<Category> findByIsDeletedTrue();
}
