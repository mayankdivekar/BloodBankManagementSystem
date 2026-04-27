package com.bloodbank.controller;

import com.bloodbank.model.BloodStock;
import com.bloodbank.service.BloodStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stock")
public class BloodStockController {

    @Autowired
    private BloodStockService bloodStockService;

    @GetMapping
    public String listStock(Model model) {
        model.addAttribute("stocks", bloodStockService.getAllBloodStock());
        return "stock/list";
    }

    @GetMapping("/add")
    public String addStockForm(Model model) {
        model.addAttribute("stock", new BloodStock());
        return "stock/add";
    }

    @PostMapping("/add")
    public String saveStock(@ModelAttribute BloodStock stock) {
        bloodStockService.saveBloodStock(stock);
        return "redirect:/stock";
    }

    @GetMapping("/delete/{id}")
    public String deleteStock(@PathVariable Long id) {
        bloodStockService.deleteBloodStock(id);
        return "redirect:/stock";
    }
}