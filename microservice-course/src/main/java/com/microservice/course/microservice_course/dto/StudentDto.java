package com.microservice.course.microservice_course.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * Data Transfer Object (DTO) representing a student.
 * 
 * Used to transfer student data between microservices or layers without exposing
 * the full entity or database schema.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
	String name;
	String lastName;
	String email;
	long courseId;

}
