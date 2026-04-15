package com.example.demo.controller;
import com.example.demo.services.*;
import com.example.demo.model.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentService service;
	public StudentController(StudentService service) {
	    this.service = service;}
	
	    @PostMapping
	    public Student createStudent(@RequestBody Student student) {
	        return service.saveStudent(student);
	    }

	    @GetMapping
	    public List<Student> getStudents() {
	        return service.getAllStudents();
	    }
	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable Long id) {
	        System.out.println("DELETE API HIT with ID: " + id);
	        service.deleteStudent(id);
	        return "Student deleted successfully";
	    }
	    @PutMapping("/{id}")
	    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
	        return service.updateStudent(id, student);
	    }
	}
