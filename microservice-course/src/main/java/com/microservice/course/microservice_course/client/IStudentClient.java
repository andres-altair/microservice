package com.microservice.course.microservice_course.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservice.course.microservice_course.dto.StudentDto;

/**
 * Feign client interface for communicating with the Student Microservice.
 * 
 * This client is used by the Course Microservice to retrieve students based on
 * their enrolled course.
 */
@FeignClient(name = "msvc-student", url = "localhost:8090/api/student")
public interface IStudentClient {
	/**
	 * Fetches all students enrolled in a specific course.
	 *
	 * @param idCourse the ID of the course
	 * @return a list of students enrolled in the given course
	 */
	@GetMapping("/search-by-course/{idCourse}")
	List<StudentDto> findAllStudentByCourse(@PathVariable long idCourse);

}
