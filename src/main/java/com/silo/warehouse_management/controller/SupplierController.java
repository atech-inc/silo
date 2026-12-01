package com.silo.warehouse_management.controller;

import com.silo.warehouse_management.entity.Supplier;
import com.silo.warehouse_management.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        return "suppliers/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "suppliers/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Supplier supplier, Model model,
                       RedirectAttributes redirectAttributes) {
        try {
            supplierService.createSupplier(supplier);
            redirectAttributes.addFlashAttribute("success", "Supplier saved");
            return "redirect:/suppliers";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "suppliers/form";
        }
    }
}