package com.anubhav.restapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.anubhav.restapi.entity.Student;
import com.anubhav.restapi.repository.studentrepository;

@RestController
public class StudentController {
	
	@Autowired
	studentrepository repo;
	
	//get all the student
	//localhost:8080/students
	@GetMapping("/students")
	public List<Student> getAllStudent(){
		
		List<Student> students = repo.findAll();
		
		return students;
		
	}
	
	@GetMapping("/students/{id}")
	public Student getstuStudent(@PathVariable int id) {
		
		Student student = repo.findById(id).get();
		
		return student;
	}
	
	@PostMapping("/students/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createStudent(@RequestBody Student student) {
		
		repo.save(student);
	
	}
	
	@PutMapping("/students/update/{id}")
	public Student upadteStudent(@PathVariable int id) {
		Student student = repo.findById(id).get();
		student.setName("Aviral");
		student.setPercentage(98);
		repo.save(student);
		return student;
				
	}
	
	@DeleteMapping("/students/delete/{id}")
	public void deleteStudent(@PathVariable int id) {
		Student student = repo.findById(id).get();
		repo.delete(student);
		
	}

}
