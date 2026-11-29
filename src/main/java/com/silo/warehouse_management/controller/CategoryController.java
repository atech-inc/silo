package com.silo.warehouse_management.controller;

import com.silo.warehouse_management.entity.Category;
import com.silo.warehouse_management.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Category storeCategory(@RequestBody Category category) {
        return categoryService.storeCategory(category);
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.findAllCategory();
    }
}