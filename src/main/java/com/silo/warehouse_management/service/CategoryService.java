package com.silo.warehouse_management.service;

import com.silo.warehouse_management.entity.Category;
import com.silo.warehouse_management.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
   @Autowired
    private CategoryRepository categoryRepository;

   public Category createCategory(Category category){
//       IS THE NAME MISSING OR BLANK
       if(category.getCategoryName() == null || category.getCategoryName().trim().isEmpty()){
           throw new IllegalArgumentException("Category Name required");
       }
//       DUPLICATES CATEGORY
       if(categoryRepository.existsByCategoryName(category.getCategoryName().trim())){
           throw new IllegalArgumentException("Category Already exist");
       }
//       SAVE AND RETURN
       Category saved = categoryRepository.save(category);
       System.out.println(">>> SAVED with id: " + saved.getCategoryId());
       return saved;
   }

//   TO FETCH ALL CATEGORIES
   public List<Category> getAllCategories(){
       return categoryRepository.findAll();
   }

}
