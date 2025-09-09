package com.microservice.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.student.entities.Student;
import com.microservice.student.service.IStudentService;


/**
 * REST controller for handling course-related HTTP requests.
 * 
 * Provides endpoints to create course, fetch all course, and retrieve
 * course by ID.
 */
@RestController
@RequestMapping("/api/student")
public class StudentController {

	@Autowired
	private IStudentService iStudentService;

	/**
	 * Endpoint to create a new course.
	 *
	 * @param student the student data from the request body
	 */
	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	public void saveCourse(@RequestBody Student student) {
		iStudentService.save(student);
	}

	/**
	 * Endpoint to retrieve all students.
	 *
	 * @return a ResponseEntity containing the list of all students
	 */
	@GetMapping
	public ResponseEntity<?> findAllStudents() {
		return ResponseEntity.ok(iStudentService.findAll());

	}

	/**
	 * Endpoint to retrieve a student by their ID.
	 *
	 * @param id the ID of the student to retrieve
	 * @return a ResponseEntity containing the student if found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<?> findbStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(iStudentService.findById(id));
	}
	
	@GetMapping("/search-by-course/{idCourse}")
	public ResponseEntity<?> findByIdCourse(@PathVariable long idCourse) {
		return ResponseEntity.ok(iStudentService.findByIdCourse(idCourse));
	}
	

}
