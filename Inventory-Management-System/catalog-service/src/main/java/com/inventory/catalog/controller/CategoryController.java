package com.inventory.catalog.controller;

import com.inventory.catalog.service.CategoryService;
import com.inventory.catalog.entity.Category;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService categoryService;
    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }
    @PostMapping
    public Category addCategory(@Valid @RequestBody Category category){
        return categoryService.addCategory(category);
    }
    @GetMapping
    public List<Category> getAllCategory(){
        return categoryService.getAllCategory();
    }
    @GetMapping("/{categoryId}")
    public Category getCategoryById(@PathVariable Long categoryId){
        return categoryService.getCategoryByCategoryId(categoryId);
    }
    @GetMapping("/deleted")
    public List<Category> getRecentlyDeleted(){
        return categoryService.getRecentlyDeleted();
    }
    @PutMapping("/restore/{categoryId}")
    public Category restoreCategory(@PathVariable Long categoryId){
        return categoryService.restoreCategory(categoryId);
    }
    @PutMapping("/{categoryId}")
    public Category updateCategory(@PathVariable Long categoryId,@Valid @RequestBody Category updatedCategory){
        return categoryService.updateCategory(categoryId,updatedCategory);
    }

    @DeleteMapping("/{categoryId}")
    public Category deleteCategory(@PathVariable Long categoryId){
        return categoryService.deleteCategory(categoryId);
    }
    @DeleteMapping("/force/{categoryId}")
    public String forceDeleteCategory(@PathVariable Long categoryId){
        categoryService.forceDelete(categoryId);
        return "The category is deleted it won't appear in history.";
    }

}
