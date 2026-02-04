package com.example.nursery.controller;

import com.example.nursery.entity.GardenKit;
import com.example.nursery.entity.Plant;
import com.example.nursery.entity.Seed;
import com.example.nursery.service.ContactService;
import com.example.nursery.service.DashboardService;
import com.example.nursery.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DashboardService dashboardService;
    @Autowired
    private ProductService productService;
    @Autowired
    private ContactService contactService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("stats", dashboardService.getStats());
        return "admin/dashboard";
    }

    @GetMapping("/messages")
    public String messages(Model model) {
        model.addAttribute("messages", contactService.getAllMessages());
        return "admin/messages";
    }

    // --- Plants ---
    @GetMapping("/plants/add")
    public String addPlantForm(Model model) {
        model.addAttribute("plant", new Plant());
        return "admin/plant-form";
    }

    @PostMapping("/plants/save")
    public String savePlant(@ModelAttribute Plant plant) {
        productService.savePlant(plant);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/plants/delete/{id}")
    public String deletePlant(@PathVariable Long id) {
        productService.deletePlant(id);
        return "redirect:/admin/dashboard";
    }

    // --- Seeds (Simplified for brevity, can duplicate plant logic) ---
    @GetMapping("/seeds/add")
    public String addSeedForm(Model model) {
        model.addAttribute("seed", new Seed());
        return "admin/seed-form";
    }

    @PostMapping("/seeds/save")
    public String saveSeed(@ModelAttribute Seed seed) {
        productService.saveSeed(seed);
        return "redirect:/admin/dashboard";
    }

    // --- Kits ---
    @GetMapping("/kits/add")
    public String addKitForm(Model model) {
        model.addAttribute("kit", new GardenKit());
        return "admin/kit-form";
    }

    @PostMapping("/kits/save")
    public String saveKit(@ModelAttribute GardenKit kit) {
        productService.saveKit(kit);
        return "redirect:/admin/dashboard";
    }
}
