package com.example.demo;

/**
 * Migrated to Java 23 by Java Migration Accelerator
 * Original location: StudentRepository.java
 * Package: com.example.demo
 */


import com.example.demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}