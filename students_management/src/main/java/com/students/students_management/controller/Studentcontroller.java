package com.students.students_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.students.students_management.entities.Student;
import com.students.students_management.services.Studentservice;

@RestController
@RequestMapping("/students")
public class Studentcontroller {
    @Autowired
    private Studentservice ss;
    
    @PostMapping("/Add")
    public String addstudent(@RequestBody Student s){
        return ss.savestudent(s);
    }
    @GetMapping("/Get")
    public List<Student>getAllstudent(){
        return ss.getallstudents();
        
    }
     @GetMapping("/student/{id}")
    public Student getstudentbyid(@PathVariable int id) {
        return ss.getstudentbyid(id);
    }
    @PutMapping("/update/{id}")
    public String updatestudent(@RequestBody Student s, @PathVariable int id) {
        return ss.updatestudent(s, id);
    }

    
    @DeleteMapping("/deletebyid/{id}")
    public String deletestudent(@PathVariable int id) {
        return ss.deletestudent(id);
    }
    
}
