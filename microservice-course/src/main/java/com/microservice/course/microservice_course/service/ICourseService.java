package com.microservice.course.microservice_course.service;

import java.util.List;

import com.microservice.course.microservice_course.entities.Course;
import com.microservice.course.microservice_course.http.response.StudentByCourseResponse;

/**
 * ICourseService defines the contract for managing course-related operations
 * within the course microservice.
 * 
 * This interface includes basic CRUD operations and a method to retrieve
 * students associated with a specific course.
 */
public interface ICourseService {
	/**
	 * Retrieves a list of all course.
	 * 
	 * @return a list containing all {@link Course} entities.
	 */
	List<Course> findAll();

	/**
	 * Retrieves a course by their unique ID.
	 * 
	 * @param id the unique identifier of the course.
	 * @return the {@link Course} entity with the given ID, or null if not found.
	 */
	Course findById(long id);

	/**
	 * Saves a course entity to the data store.
	 * 
	 * If the course already exists (based on ID), it may update the existing
	 * record; otherwise, it creates a new course entry.
	 * 
	 * @param student the {@link Course} entity to be saved.
	 */
	void save(Course student);
	
	  /**
     * Retrieves the course and all associated students by course ID.
     * 
     * This method uses inter-service communication (e.g., Feign) to fetch
     * student data from the student microservice.
     * 
     * @param idCourse the unique identifier of the course.
     * @return a {@link StudentByCourseResponse} containing course and student details.
     */
	StudentByCourseResponse findStudentsByCourse(long idCourse);


}
