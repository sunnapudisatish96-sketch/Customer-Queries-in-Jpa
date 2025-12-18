package com.example2.tt.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example2.tt.entity.Student;
import com.example2.tt.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor

public class StudentController {
	private final StudentRepository studentRepo;
	@PostMapping
	public Student saveStudent(@RequestBody Student student) {
		return studentRepo.save(student);
	}
	@GetMapping
	public List<Student>getAllStudents(){
		System.out.println("Fetching from dataBase");
		return studentRepo.findAll();
		
	}

}
