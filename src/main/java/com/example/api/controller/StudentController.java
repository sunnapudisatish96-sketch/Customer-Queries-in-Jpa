package com.example.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api.entity.Student;
import com.example.api.repository.StudentRepository;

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
		return studentRepo.findAll();
	}

}
