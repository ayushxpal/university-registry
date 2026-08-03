package com.university.api.controller;

import com.university.api.model.Student;
import com.university.api.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        boolean success = studentService.addStudent(student);
        if (success) {
            return "SUCCESS: Student " + student.getName() + " registered successfully!";
        } else {
            return "ERROR: Student with ID " + student.getId() + " already exists!";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        boolean success = studentService.deleteStudent(id);
        if (success) {
            return "SUCCESS: Student with ID " + id + " has been deleted.";
        } else {
            return "ERROR: Student with ID " + id + " not found!";
        }
    }

    // 4. GET: Search students with CGPA >= min (Derived query test endpoint)
    // Route: GET http://localhost:8080/api/students/search/cgpa?min=9.0
    @GetMapping("/search/cgpa")
    public List<Student> searchByCgpa(@RequestParam double min) {
        return studentService.getStudentsByMinCgpa(min);
    }

    // 5. GET: Lookup student by email (JPQL query test endpoint)
    // Route: GET http://localhost:8080/api/students/search/email?val=rohan@example.com
    @GetMapping("/search/email")
    public Student searchByEmail(@RequestParam String val) {
        return studentService.getStudentByEmail(val);
    }
}
