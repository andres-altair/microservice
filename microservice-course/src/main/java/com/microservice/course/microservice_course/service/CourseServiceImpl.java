package com.microservice.course.microservice_course.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.course.microservice_course.client.IStudentClient;
import com.microservice.course.microservice_course.dto.StudentDto;
import com.microservice.course.microservice_course.entities.Course;
import com.microservice.course.microservice_course.http.response.StudentByCourseResponse;
import com.microservice.course.microservice_course.persistence.ICourseRepository;

/**
 * Implementation of the {@link ICourseService} interface.
 *
 * This service handles business logic for course-related operations.
 */
@Service
public class CourseServiceImpl implements ICourseService {

	@Autowired
	private ICourseRepository iCourseRepository;

	@Autowired
	private IStudentClient iStudentClient;


	@Override
	public List<Course> findAll() {

		return iCourseRepository.findAll();
	}

	@Override
	public Course findById(long id) {

		return iCourseRepository.findById(id).orElseThrow();
	}

	@Override
	public void save(Course course) {

		iCourseRepository.save(course);

	}

	@Override
	public StudentByCourseResponse findStudentsByCourse(long idCourse) {

		Course course = iCourseRepository.findById(idCourse).orElseThrow();
		List<StudentDto> studentDtos = iStudentClient.findAllStudentByCourse(idCourse);
		return StudentByCourseResponse.builder()
		.courseName(course.getName())
        .teacher(course.getTeacher())
        .studentDtos(studentDtos)
        .build();
	}
	}


