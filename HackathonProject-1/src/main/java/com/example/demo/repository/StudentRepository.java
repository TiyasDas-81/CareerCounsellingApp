package com.example.demo.repository;

import com.example.demo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student by email and password for login
    Student findByEmailAndPassword(String email, String password);

    // Find student by email (for duplicate check)
    Student findByEmail(String email);
}
