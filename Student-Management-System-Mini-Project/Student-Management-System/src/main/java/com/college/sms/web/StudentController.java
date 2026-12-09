package com.college.sms.web;

import com.college.sms.model.*;
import com.college.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){this.service=service;}

    @GetMapping({"/","/students"}) public String list(@RequestParam(defaultValue="") String q,
        @RequestParam(defaultValue="0") int page, Model model) {
        Page<Student> result=service.search(q,page);
        model.addAttribute("students",result); model.addAttribute("q",q);
        model.addAttribute("departments",service.allDepartments()); model.addAttribute("courses",service.allCourses());
        model.addAttribute("studentCount",service.count()); return "students";
    }
    @GetMapping("/students/new") public String createForm(Model model) {
        model.addAttribute("student",new Student()); formData(model); return "student-form";
    }
    @GetMapping("/students/edit/{id}") public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("student",service.find(id).orElseThrow()); formData(model); return "student-form";
    }
    @PostMapping("/students/save") public String save(@Valid @ModelAttribute Student student, BindingResult errors,
        @RequestParam(required=false) Long departmentId, @RequestParam(required=false) Long[] courseIds,
        Model model, RedirectAttributes flash) {
        if(errors.hasErrors()) { formData(model); return "student-form"; }
        service.save(student,departmentId,courseIds);
        flash.addFlashAttribute("message","Student saved successfully.");
        return "redirect:/students";
    }
    @PostMapping("/students/delete/{id}") public String delete(@PathVariable Long id, RedirectAttributes flash) {
        service.delete(id); flash.addFlashAttribute("message","Student deleted."); return "redirect:/students";
    }
    private void formData(Model model){model.addAttribute("departments",service.allDepartments());model.addAttribute("courses",service.allCourses());}
}
