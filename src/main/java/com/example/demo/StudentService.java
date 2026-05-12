package com.example.demo;

/**
 * Migrated to Java 23 by Java Migration Accelerator
 * Original location: StudentService.java
 * Package: com.example.demo
 */


import com.example.demo.entity.Student;
import java.util.List;

public interface StudentService {

    Student createStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
}