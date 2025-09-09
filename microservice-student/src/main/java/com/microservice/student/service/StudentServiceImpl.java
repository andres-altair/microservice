package com.microservice.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.student.entities.Student;
import com.microservice.student.persistence.IStudentRepository;

/**
 * Implementation of the {@link IStudentService} interface.
 * 
 * This service handles business logic for student-related operations.
 */
@Service
public class StudentServiceImpl implements IStudentService {

	@Autowired
	private IStudentRepository iStudentRepository;

	@Override
	public List<Student> findAll() {

		return iStudentRepository.findAll();
	}

	@Override
	public Student findById(long id) {

		return iStudentRepository.findById(id).orElseThrow();
	}

	@Override
	public void save(Student student) {

		iStudentRepository.save(student);

	}

	@Override
	public List<Student> findByIdCourse(Long idCourse) {

		return iStudentRepository.findAllStudent(idCourse);
	}

}
