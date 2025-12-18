package com.example2.tt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example2.tt.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{

}
