package com.praneeth.praneeth_demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "roll number is required")
    @Column(unique = true)
    private String rollNo;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "course is required")
    private String course;

    @NotNull(message = "marks are required")
    @DecimalMin(value = "0.0", message = "marks cannot be less than 0")
    @DecimalMax(value = "100.0", message = "marks cannot be more than 100")
    private Double marks;

    public Student() {

    }

    public Student(String rollNo, String name, String course, Double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getRollNo() {
        return rollNo;
    }
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public Double getMarks() {
        return marks;
    }
    public void setMarks(Double marks) {
        this.marks = marks;
    }
}
