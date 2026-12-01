package com.silo.warehouse_management.controller;

import com.silo.warehouse_management.entity.Category;
import com.silo.warehouse_management.entity.Product;
import com.silo.warehouse_management.entity.Supplier;
import com.silo.warehouse_management.service.CategoryService;
import com.silo.warehouse_management.service.ProductService;
import com.silo.warehouse_management.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private SupplierService supplierService;

    // The form needs dropdown data every time it is shown, so we load it in one place.
    private void loadDropdowns(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        model.addAttribute("title", "All Products");
        return "products/list";
    }

    @GetMapping("/low-stock")
    public String lowStock(Model model) {
        model.addAttribute("products", productService.lowStockProducts());
        model.addAttribute("title", "Low Stock Products");
        return "products/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        Product product = new Product();
        product.setCategory(new Category());   // so th:field="*{category.categoryId}" doesn't hit null
        product.setSupplier(new Supplier());
        model.addAttribute("product", product);
        loadDropdowns(model);
        return "products/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Product product, Model model,
                       RedirectAttributes redirectAttributes) {
        try {
            productService.createProduct(product);
            redirectAttributes.addFlashAttribute("success", "Product saved");
            return "redirect:/products";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            loadDropdowns(model);   // the form is shown again, so it needs its dropdowns again
            return "products/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("product", productService.getProductById(id));
            loadDropdowns(model);
            return "products/form";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/products";
        }
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Integer id, @ModelAttribute Product product,
                         Model model, RedirectAttributes redirectAttributes) {
        product.setProductId(id);   // your updateProduct reads the id from the product itself
        try {
            productService.updateProduct(product);
            redirectAttributes.addFlashAttribute("success", "Product updated");
            return "redirect:/products";
        } catch (IllegalArgumentException e) {
            model.addAttribute("product", product);
            model.addAttribute("error", e.getMessage());
            loadDropdowns(model);
            return "products/form";
        }
    }
}