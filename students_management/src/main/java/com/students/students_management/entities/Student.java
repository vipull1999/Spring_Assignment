package com.students.students_management.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity 
public class Student {
    @Id
    private int id;
    @Column
    private String name;
    @Column
    private String course;
}
