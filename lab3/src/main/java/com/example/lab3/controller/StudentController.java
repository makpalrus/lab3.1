package com.example.lab3.controller;

import com.example.lab3.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
public class StudentController {
    private ArrayList<Student> students=new ArrayList<>();
    private long idCounter=1l;

    @GetMapping("/")
    public String indexPage(Model model){
        model.addAttribute("students",students);
        return "students";
    }
    @GetMapping("/add-student")
    public String addStudentPage(){
        return "addStudent";
    }
    @PostMapping("/add-student")
    public String addStudent(@RequestParam String name,
                             @RequestParam String surname,
                             @RequestParam int exam){
        String mark;
        if(exam>=90) mark="A";
        else if(exam>=75) mark ="B";
        else if(exam>=50) mark ="C";
        else mark="F";

        Student student=new Student(idCounter++,name,surname,exam,mark);
        students.add(student);

        return "redirect:/";
    }
}
