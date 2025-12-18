package com.example2.tt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example2.tt.entity.Course;

public interface CourseRepository extends JpaRepository<Course,Long>{

}
