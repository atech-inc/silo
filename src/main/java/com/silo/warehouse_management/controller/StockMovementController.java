package com.silo.warehouse_management.controller;

import com.silo.warehouse_management.entity.Product;
import com.silo.warehouse_management.entity.StockMovement;
import com.silo.warehouse_management.entity.User;
import com.silo.warehouse_management.enums.MovementType;
import com.silo.warehouse_management.service.ProductService;
import com.silo.warehouse_management.service.StockMovementService;
import com.silo.warehouse_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/movements")
public class StockMovementController {

    @Autowired
    private StockMovementService stockMovementService;
    @Autowired
    private ProductService productService;
    @Autowired
    private UserService userService;

    // The form needs three dropdowns, so we load them in one place.
    private void loadDropdowns(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("movementTypes", MovementType.values());
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("movements", stockMovementService.getAllMovements());
        return "movements/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        StockMovement movement = new StockMovement();
        movement.setProduct(new Product());   // so *{product.productId} doesn't hit null
        movement.setUser(new User());
        model.addAttribute("stockMovement", movement);
        loadDropdowns(model);
        return "movements/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute StockMovement stockMovement, Model model,
                       RedirectAttributes redirectAttributes) {
        try {
            stockMovementService.createStockMovement(stockMovement);
            redirectAttributes.addFlashAttribute("success", "Stock movement recorded");
            return "redirect:/movements";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            loadDropdowns(model);
            return "movements/form";
        }
    }
}