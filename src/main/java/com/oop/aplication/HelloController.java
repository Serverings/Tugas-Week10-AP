package com.oop.aplication;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("/")
    public String showProfile(Model model) {

        List<Student.Course> courses = Arrays.asList(
            new Student.Course("CS101", "Intro to Programming", 3, "A"),
            new Student.Course("CS201", "Data Structures", 3, "A-")
        );

        List<Student.Achievement> achievements = Arrays.asList(
            new Student.Achievement("Dean's List", "2024", "🏆")
        );

        List<String> hobbies = Arrays.asList("Coding", "Gaming", "Reading");

        //  ISI DATA KAMU DI SINI ↓
        Student student = new Student(
            "Jevlin Misael Chandra",   
            "2086022510023",           
            "Fullstack Development", 
            "Faculty Informatika",  
            2,                         
            3.61,                      
            "jchandra10@student.ciputra.ac.id",    
            "Universitas Ciputra",        
            "https://api.dicebear.com/7.x/initials/svg?seed=JMC", 
            hobbies,
            courses,
            achievements
        );

        model.addAttribute("student", student);
        return "profile"; // nama file HTML di folder templates
    }
}