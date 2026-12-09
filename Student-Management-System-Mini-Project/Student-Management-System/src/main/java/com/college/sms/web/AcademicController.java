package com.college.sms.web;

import com.college.sms.model.*;
import com.college.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AcademicController {
    private final StudentService service;
    public AcademicController(StudentService service){this.service=service;}
    @GetMapping("/departments") public String departments(Model model){model.addAttribute("departments",service.allDepartments());return "departments";}
    @PostMapping("/departments") public String addDepartment(@RequestParam String name,@RequestParam(required=false) String description,RedirectAttributes f){
        service.addDepartment(new Department(name,description));f.addFlashAttribute("message","Department added.");return "redirect:/departments";
    }
    @PostMapping("/departments/delete/{id}") public String deleteDepartment(@PathVariable Long id,RedirectAttributes f){
        service.deleteDepartment(id);f.addFlashAttribute("message","Department deleted.");return "redirect:/departments";
    }
    @GetMapping("/courses") public String courses(Model model){model.addAttribute("courses",service.allCourses());return "courses";}
    @PostMapping("/courses") public String addCourse(@RequestParam String title,@RequestParam(required=false) String description,RedirectAttributes f){
        service.addCourse(new Course(title,description));f.addFlashAttribute("message","Course added.");return "redirect:/courses";
    }
    @PostMapping("/courses/delete/{id}") public String deleteCourse(@PathVariable Long id,RedirectAttributes f){
        service.deleteCourse(id);f.addFlashAttribute("message","Course deleted.");return "redirect:/courses";
    }
}
