package com.praneeth.praneeth_demo.repository;

import com.praneeth.praneeth_demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByCourseIgnoreCase(String course);

    Optional<Student> findByRollNo(String rollNo);
}
