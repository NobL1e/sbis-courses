package com.example.sbis_courses.controller;

import com.example.sbis_courses.entity.Course;
import com.example.sbis_courses.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    
    private final CourseService courseService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        model.addAttribute("pageTitle", "Корпоративные курсы СБИС");
        return "home";
    }
    
    @GetMapping("/tests")
    public String tests(Model model) {
        model.addAttribute("pageTitle", "Тесты по курсам");
        return "tests";
    }
}