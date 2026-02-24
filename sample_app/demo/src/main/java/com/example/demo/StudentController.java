package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {

    private List<Student> studentList = new ArrayList<>();

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam int age,
                             @RequestParam String course,
                             Model model) {

        studentList.add(new Student(name, age, course));
        model.addAttribute("students", studentList);
        return "students";
    }

    @GetMapping("/students")
    public String viewStudents(Model model) {
        model.addAttribute("students", studentList);
        return "students";
    }

    static class Student {
        String name;
        int age;
        String course;

        Student(String name, int age, String course) {
            this.name = name;
            this.age = age;
            this.course = course;
        }

        public String getName() { return name; }
        public int getAge() { return age; }
        public String getCourse() { return course; }
    }
}