package com.example.studentcrud.service;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service layer: business logic between Controller and Repository.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public boolean createStudent(Student student) {
        return studentRepository.save(student) > 0;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    public boolean updateStudent(Integer id, Student student) {
        return studentRepository.update(id, student) > 0;
    }

    public boolean deleteStudent(Integer id) {
        return studentRepository.deleteById(id) > 0;
    }
}
