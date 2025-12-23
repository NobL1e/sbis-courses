package com.example.sbis_courses.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {
    
    @GetMapping("/test")
    public String testPage(Model model) {
        model.addAttribute("message", "Тестовая страница работает!");
        return "test";
    }
}