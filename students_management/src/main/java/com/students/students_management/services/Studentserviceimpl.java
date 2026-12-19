package com.students.students_management.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.students.students_management.entities.Student;
import com.students.students_management.repository.Studentrepository;
@Service
public class Studentserviceimpl implements Studentservice {
   @Autowired
    private Studentrepository sr;
    @Override
    public String savestudent(Student s){
        sr.save(s);
        return "inserted";
    }

        @Override
        public List<Student>getallstudents(){
            return sr.findAll();
        }

        @Override
        public Student getstudentbyid(int id){
            Student s1 = sr.findById(id).get();
            return s1;

        }
        @Override
        public String updatestudent(Student s, int id){
            Student s2 = sr.findById(id).get();
            s2.setName(s.getName());
            s2.setCourse(s.getCourse());

            sr.save(s2);
            return "updated";
        }
          @Override
    public String deletestudent(int id) {
        sr.deleteById(id);
        return "deleted";
    }

        
    }

