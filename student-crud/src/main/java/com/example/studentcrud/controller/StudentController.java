package com.example.studentcrud.controller;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller layer: exposes RESTful endpoints, delegates to StudentService.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /** POST /students — Create a new student */
    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student) {
        boolean created = studentService.createStudent(student);
        if (created) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Student created successfully.");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create student.");
    }

    /** GET /students — Retrieve all students */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    /** GET /students/{id} — Retrieve a student by ID */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Integer id) {
        Optional<Student> student = studentService.getStudentById(id);
        return student.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Student with ID " + id + " not found."));
    }

    /** PUT /students/{id} — Update an existing student */
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        boolean updated = studentService.updateStudent(id, student);
        if (updated) return ResponseEntity.ok("Student with ID " + id + " updated successfully.");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student with ID " + id + " not found.");
    }

    /** DELETE /students/{id} — Delete a student by ID */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        boolean deleted = studentService.deleteStudent(id);
        if (deleted) return ResponseEntity.ok("Student with ID " + id + " deleted successfully.");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student with ID " + id + " not found.");
    }
}
