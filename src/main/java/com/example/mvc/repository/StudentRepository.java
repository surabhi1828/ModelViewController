package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email); // Needed to prevent duplicate emails [cite: 62]
    List<Student> findByCourse(String course); // Retrieve students by course [cite: 41]
}