package com.university.api.service;

import com.university.api.model.Student;
import com.university.api.repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostConstruct
    public void initData() {
        if (studentRepository.count() == 0) {
            studentRepository.save(new Student(101, "Rohan", "rohan@example.com", 8.5));
            studentRepository.save(new Student(102, "Priya", "priya@example.com", 9.2));
        }
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public boolean addStudent(Student student) {
        if (studentRepository.existsById(student.getId())) {
            return false;
        }
        studentRepository.save(student);
        return true;
    }

    public boolean deleteStudent(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Custom Query 1: Fetch students by minimum CGPA threshold (Derived Query)
    public List<Student> getStudentsByMinCgpa(double minCgpa) {
        return studentRepository.findByCgpaGreaterThanEqual(minCgpa);
    }

    // Custom Query 2: Fetch student by email lookup (JPQL Query)
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmailCustom(email);
    }
}
