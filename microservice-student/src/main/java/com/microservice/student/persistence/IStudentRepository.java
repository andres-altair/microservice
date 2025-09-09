package com.microservice.student.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.microservice.student.entities.Student;

/**
 * Repository interface for accessing Student entities from the database.
 * 
 * Extends JpaRepository to provide CRUD operations.
 */
@Repository
public interface IStudentRepository extends JpaRepository<Student, Long> {

    /**
     * Retrieves a list of students who are enrolled in a specific course.
     * 
     * @param idCourse the ID of the course.
     * @return a list of {@link Student} entities enrolled in the specified course.
     */
    @Query("SELECT s FROM Student s WHERE s.courseId = :idCourse")
    List<Student> findAllStudent(@Param("idCourse") long idCourse);

    /*
     * Alternative Spring Data JPA derived query method:
     * Uncomment if your Student entity has a field named 'courseId' (case-sensitive).
     *
     * List<Student> findAllByCourseId(long idCourse);
     */
}
