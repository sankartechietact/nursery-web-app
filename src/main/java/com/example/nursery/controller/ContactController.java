package com.example.nursery.controller;

import com.example.nursery.entity.ContactMessage;
import com.example.nursery.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @Autowired
    private ContactService contactService;

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("message", new ContactMessage());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@ModelAttribute ContactMessage message, Model model) {
        contactService.saveMessage(message);
        model.addAttribute("success", "Thank you! We will reach out soon.");
        model.addAttribute("message", new ContactMessage());
        return "contact";
    }
}
