package com.microservice.course.microservice_course.controller;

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

import com.microservice.course.microservice_course.entities.Course;
import com.microservice.course.microservice_course.service.ICourseService;

/**
 * REST controller for handling courses-related HTTP requests.
 * 
 * Provides endpoints to create courses, fetch all courses, and retrieve
 * courses by ID.
 */
@RestController
@RequestMapping("/api/course")
public class CourseController {

	@Autowired
	private ICourseService iCourseService;

	/**
	 * Endpoint to create a new course.
	 *
	 * @param course the course data from the request body
	 */
	@PostMapping("/create")
	@ResponseStatus(HttpStatus.CREATED)
	public void saveCourse(@RequestBody Course course) {
		iCourseService.save(course);
	}

	/**
	 * Endpoint to retrieve all course.
	 *
	 * @return a ResponseEntity containing the list of all courses
	 */
	@GetMapping
	public ResponseEntity<?> findAllCourses() {
		return ResponseEntity.ok(iCourseService.findAll());

	}

	/**
	 * Endpoint to retrieve a course by their ID.
	 *
	 * @param id the ID of the course to retrieve
	 * @return a ResponseEntity containing the course if found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<?> findCourseById(@PathVariable Long id) {
		return ResponseEntity.ok(iCourseService.findById(id));
	}

    @GetMapping("/search-student/{idCourse}")
    public ResponseEntity<?>findStudentsByIdCourse(@PathVariable Long idCourse){
        return ResponseEntity.ok(iCourseService.findStudentsByCourse(idCourse));
    }

}
