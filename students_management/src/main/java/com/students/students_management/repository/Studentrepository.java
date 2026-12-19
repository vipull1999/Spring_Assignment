package com.students.students_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.students.students_management.entities.Student;

public interface Studentrepository extends JpaRepository<Student,Integer> {
    
}
