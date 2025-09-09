package com.microservice.student.service;

import java.util.List;

import com.microservice.student.entities.Student;

/**
 * IStudentService defines the contract for managing student-related operations
 * within the student microservice.
 * 
 * This interface includes basic CRUD operations and a method for querying
 * students by course ID.
 */
public interface IStudentService {
	/**
	 * Retrieves a list of all students.
	 * 
	 * @return a list containing all {@link Student} entities.
	 */
	List<Student> findAll();

	/**
	 * Retrieves a student by their unique ID.
	 * 
	 * @param id the unique identifier of the student.
	 * @return the {@link Student} entity with the given ID, or null if not found.
	 */
	Student findById(long id);

	/**
	 * Saves a student entity to the data store.
	 * 
	 * If the student already exists (based on ID), it may update the existing
	 * record; otherwise, it creates a new student entry.
	 * 
	 * @param student the {@link Student} entity to be saved.
	 */
	void save(Student student);

	/**
	 * Retrieves a list of students enrolled in a specific course.
	 * 
	 * @param idCourse the unique identifier of the course.
	 * @return a list of {@link Student} entities enrolled in the specified course.
	 */
	List<Student> findByIdCourse(Long idCourse);

}
