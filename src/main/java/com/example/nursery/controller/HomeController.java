package com.example.nursery.controller;

import com.example.nursery.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredPlants", productService.getFeaturedPlants());
        model.addAttribute("featuredSeeds", productService.getFeaturedSeeds());
        model.addAttribute("featuredKits", productService.getFeaturedKits());
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
