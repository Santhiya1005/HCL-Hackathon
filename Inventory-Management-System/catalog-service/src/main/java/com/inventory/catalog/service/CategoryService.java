package com.inventory.catalog.service;

import com.inventory.catalog.repository.CategoryRepository;
import com.inventory.catalog.entity.Category;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import com.inventory.catalog.exception.ResourceNotFoundException;
import com.inventory.catalog.repository.ProductRepository;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    public CategoryService(CategoryRepository categoryRepository,ProductRepository productRepository){
        this.categoryRepository=categoryRepository;
        this.productRepository=productRepository;
    }

    public Category addCategory(Category category){
        return categoryRepository.save(category);
    }
    public List<Category> getAllCategory(){
        return categoryRepository.findByIsDeletedFalse();
    }
    public Category getCategoryByCategoryId(Long categoryId){
        return categoryRepository.findByCategoryIdAndIsDeletedFalse(categoryId).orElseThrow(()-> new ResourceNotFoundException("Category not found with ID: "+categoryId));
    }
    public Category updateCategory(Long categoryId,Category updatedCategory){
        Category existingCategory=categoryRepository.findByCategoryIdAndIsDeletedFalse(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found with ID: "+categoryId));
        existingCategory.setCategoryName(updatedCategory.getCategoryName());
        existingCategory.setDescription(updatedCategory.getDescription());
        return categoryRepository.save(existingCategory);
    }

    //soft dlt
    public Category deleteCategory(Long categoryId){
        Category existingCategory=categoryRepository.findByCategoryIdAndIsDeletedFalse(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found with ID: "+categoryId));
        existingCategory.setIsDeleted(true);
        return categoryRepository.save(existingCategory);
    }

    //hard dlt
    public void forceDelete(Long categoryId){
        Category existingCategory=categoryRepository.findByCategoryId(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found with ID: "+categoryId));
        if(productRepository.existsByCategoryId(categoryId)){
            throw new IllegalStateException(
                    "Cannot delete category because products are associated with it."
            );
        }
        categoryRepository.delete(existingCategory);
    }

    public List<Category> getRecentlyDeleted(){
        return categoryRepository.findByIsDeletedTrue();
    }

    public Category restoreCategory(Long categoryId){
        Category existingCategory=categoryRepository.findByCategoryId(categoryId).orElseThrow(()->new ResourceNotFoundException("Category not found with ID: "+categoryId));
        if(!existingCategory.getIsDeleted()){
            throw new IllegalStateException("Category is already active");
        }
        existingCategory.setIsDeleted(false);
        return categoryRepository.save(existingCategory);
    }
}
