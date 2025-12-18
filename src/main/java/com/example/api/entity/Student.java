package com.example.api.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

//@Entity
//@Table(name="students")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@ToString(exclude="courses")
//@EqualsAndHashCode(exclude="courses")
@Entity
@Table(name="students")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude="courses")
@EqualsAndHashCode(exclude="courses")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	@ManyToMany(cascade=CascadeType.PERSIST)
	@JoinTable(
			name="student_course",
			joinColumns=@JoinColumn(name="student_id"),
			inverseJoinColumns=@JoinColumn(name="course_id")
			)
	@JsonManagedReference
	private Set<Course> courses=new HashSet<>();
	
}

//    @Id
//    @GeneratedValue(strategy=GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//
//    @ManyToMany(cascade=CascadeType.PERSIST)
//    @JoinTable(
//        name="students_course",
//        joinColumns=@JoinColumn(name="student_id"),
//        inverseJoinColumns=@JoinColumn(name="course_id")
//    )
//    @JsonManagedReference
//    private Set<Course> courses = new HashSet<>();
//}
