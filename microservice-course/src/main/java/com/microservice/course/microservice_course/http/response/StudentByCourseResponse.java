package com.microservice.course.microservice_course.http.response;

import java.util.List;

import com.microservice.course.microservice_course.dto.StudentDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentByCourseResponse {

	String courseName;
	String teacher;
	List<StudentDto>studentDtos;
	
}
