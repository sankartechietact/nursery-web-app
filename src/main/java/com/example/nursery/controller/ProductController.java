package com.example.nursery.controller;

import com.example.nursery.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/plants")
    public String listPlants(Model model) {
        model.addAttribute("products", productService.getAllPlants());
        model.addAttribute("type", "Plants");
        return "products";
    }

    @GetMapping("/seeds")
    public String listSeeds(Model model) {
        model.addAttribute("products", productService.getAllSeeds());
        model.addAttribute("type", "Seeds");
        return "products";
    }

    @GetMapping("/kits")
    public String listKits(Model model) {
        model.addAttribute("products", productService.getAllKits());
        model.addAttribute("type", "Garden Kits");
        return "products";
    }

    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {
        // Combined search result or just plants/seeds?
        // For simplicity, let's search plants first
        model.addAttribute("products", productService.searchPlants(query));
        model.addAttribute("type", "Search Results: " + query);
        return "products";
    }
}
