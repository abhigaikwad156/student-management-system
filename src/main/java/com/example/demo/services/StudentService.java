package com.example.demo.services;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
    public void deleteStudent(Long id) {
        System.out.println("Checking ID: " + id);

        if (!repository.existsById(id)) {
            System.out.println("Student NOT FOUND");
            throw new RuntimeException("Student not found");
        }

        repository.deleteById(id);
        System.out.println("Deleted successfully");
    }
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());

        return repository.save(existingStudent);
    }
}