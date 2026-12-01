package com.silo.warehouse_management.controller;

import com.silo.warehouse_management.entity.Category;
import com.silo.warehouse_management.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        // 1. put the list of categories in the model
        model.addAttribute("categories", categoryService.getAllCategories());
        // 2. return the template name
        return "categories/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        // 1. put an empty Category in the model, label "category"
        model.addAttribute("category", new Category());
        // 2. return the template name
        return "categories/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Category category, Model model,
                       RedirectAttributes redirectAttributes) {
        try {
            categoryService.createCategory(category);
            redirectAttributes.addFlashAttribute("success", "Category saved");
            return "redirect:/categories";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "categories/form";
        }

    }

}