package com.college.springdata;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.college.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    List<Student> findByEmail(String email);

    List<Student> findByNameContaining(String name);

    @Query("SELECT s FROM Student s WHERE s.email = ?1")
    Student findStudentByEmail(String email);
}
