package com.university.api.repository;

import com.university.api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // 1. Derived Query Method: Spring parses the method name to auto-generate:
    // SELECT * FROM students WHERE cgpa >= ?
    List<Student> findByCgpaGreaterThanEqual(double cgpa);

    // 2. Custom JPQL Query: Uses Java Entity and Attribute names (Student & email)
    // SELECT s FROM Student s WHERE s.email = :email
    @Query("SELECT s FROM Student s WHERE s.email = :email")
    Student findByEmailCustom(@Param("email") String email);
}
