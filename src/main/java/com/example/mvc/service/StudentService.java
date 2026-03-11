package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Create [cite: 36, 37]
    public Student addStudent(Student student) {
        // Prevent duplicate email registration [cite: 62, 67]
        Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
        if (existingStudent.isPresent()) {
            throw new IllegalArgumentException("A student with this email already exists.");
        }
        return studentRepository.save(student); // Data persists in database [cite: 69]
    }

    // Read all [cite: 40]
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Read by ID [cite: 39]
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    // Read by Course [cite: 41]
    public List<Student> getStudentsByCourse(String course) {
        return studentRepository.findByCourse(course);
    }
}