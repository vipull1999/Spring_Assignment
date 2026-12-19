package com.students.students_management.services;

import java.util.List;

import com.students.students_management.entities.Student;

public interface Studentservice {
    String savestudent(Student s);
    List<Student>getallstudents();
    public String updatestudent(Student s,int id);
    Student getstudentbyid(int id);
    String deletestudent(int id);
}
