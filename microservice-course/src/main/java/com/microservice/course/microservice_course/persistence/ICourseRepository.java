package com.microservice.course.microservice_course.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservice.course.microservice_course.entities.Course;

/**
 * Repository interface for accessing Course entities from the database.
 * 
 * Extends JpaRepository to provide CRUD operations.
 */
@Repository
public interface ICourseRepository extends JpaRepository<Course, Long> {}
