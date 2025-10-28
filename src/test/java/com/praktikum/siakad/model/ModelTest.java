package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    // Test untuk Class Course
    @Test
    void course_DefaultConstructor_ShouldInitializeCorrectly() {
        // Act
        Course course = new Course();

        // Assert
        assertNotNull(course);
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    void course_ParameterizedConstructor_ShouldSetAllFields() {
        // Act
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");

        // Assert
        assertEquals("CS101", course.getCourseCode());
        assertEquals("Programming", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(30, course.getCapacity());
        assertEquals(15, course.getEnrolledCount());
        assertEquals("Dr. Smith", course.getLecturer());
        assertNotNull(course.getPrerequisites());
    }

    @Test
    void course_SettersAndGetters_ShouldWorkCorrectly() {
        // Arrange
        Course course = new Course();

        // Act
        course.setCourseCode("CS102");
        course.setCourseName("Database");
        course.setCredits(4);
        course.setCapacity(25);
        course.setEnrolledCount(10);
        course.setLecturer("Dr. Brown");
        course.setPrerequisites(Arrays.asList("CS101"));

        // Assert
        assertEquals("CS102", course.getCourseCode());
        assertEquals("Database", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(25, course.getCapacity());
        assertEquals(10, course.getEnrolledCount());
        assertEquals("Dr. Brown", course.getLecturer());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("CS101", course.getPrerequisites().get(0));
    }

    @Test
    void course_AddPrerequisite_ShouldAddToPrerequisitesList() {
        // Arrange
        Course course = new Course();

        // Act
        course.addPrerequisite("CS100");
        course.addPrerequisite("CS101");

        // Assert
        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
        assertTrue(course.getPrerequisites().contains("CS101"));
    }

    @Test
    void course_AddPrerequisite_ShouldInitializeListIfNull() {
        // Arrange
        Course course = new Course();
        course.setPrerequisites(null); // Simulate null list

        // Act
        course.addPrerequisite("CS100");

        // Assert
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
    }

    // Test untuk Class CourseGrade
    @Test
    void courseGrade_DefaultConstructor_ShouldInitializeCorrectly() {
        // Act
        CourseGrade courseGrade = new CourseGrade();

        // Assert
        assertNotNull(courseGrade);
    }

    @Test
    void courseGrade_ParameterizedConstructor_ShouldSetAllFields() {
        // Act
        CourseGrade courseGrade = new CourseGrade("CS101", 3, 4.0);

        // Assert
        assertEquals("CS101", courseGrade.getCourseCode());
        assertEquals(3, courseGrade.getCredits());
        assertEquals(4.0, courseGrade.getGradePoint(), 0.001);
    }

    @Test
    void courseGrade_SettersAndGetters_ShouldWorkCorrectly() {
        // Arrange
        CourseGrade courseGrade = new CourseGrade();

        // Act
        courseGrade.setCourseCode("CS102");
        courseGrade.setCredits(4);
        courseGrade.setGradePoint(3.5);

        // Assert
        assertEquals("CS102", courseGrade.getCourseCode());
        assertEquals(4, courseGrade.getCredits());
        assertEquals(3.5, courseGrade.getGradePoint(), 0.001);
    }

    // Test untuk Class Enrollment
    @Test
    void enrollment_DefaultConstructor_ShouldInitializeCorrectly() {
        // Act
        Enrollment enrollment = new Enrollment();

        // Assert
        assertNotNull(enrollment);
    }

    @Test
    void enrollment_ParameterizedConstructor_ShouldSetAllFields() {
        // Arrange
        LocalDateTime now = LocalDateTime.now();

        // Act
        Enrollment enrollment = new Enrollment("ENR001", "ST001", "CS101", now, "APPROVED");

        // Assert
        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("ST001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void enrollment_SettersAndGetters_ShouldWorkCorrectly() {
        // Arrange
        Enrollment enrollment = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        // Act
        enrollment.setEnrollmentId("ENR002");
        enrollment.setStudentId("ST002");
        enrollment.setCourseCode("CS102");
        enrollment.setEnrollmentDate(now);
        enrollment.setStatus("PENDING");

        // Assert
        assertEquals("ENR002", enrollment.getEnrollmentId());
        assertEquals("ST002", enrollment.getStudentId());
        assertEquals("CS102", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    // Test untuk Class Student
    @Test
    void student_DefaultConstructor_ShouldInitializeCorrectly() {
        // Act
        Student student = new Student();

        // Assert
        assertNotNull(student);
    }

    @Test
    void student_ParameterizedConstructor_ShouldSetAllFields() {
        // Act
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");

        // Assert
        assertEquals("ST001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@email.com", student.getEmail());
        assertEquals("Computer Science", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.5, student.getGpa(), 0.001);
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void student_SettersAndGetters_ShouldWorkCorrectly() {
        // Arrange
        Student student = new Student();

        // Act
        student.setStudentId("ST002");
        student.setName("Jane Smith");
        student.setEmail("jane@email.com");
        student.setMajor("Information Systems");
        student.setSemester(4);
        student.setGpa(3.2);
        student.setAcademicStatus("PROBATION");

        // Assert
        assertEquals("ST002", student.getStudentId());
        assertEquals("Jane Smith", student.getName());
        assertEquals("jane@email.com", student.getEmail());
        assertEquals("Information Systems", student.getMajor());
        assertEquals(4, student.getSemester());
        assertEquals(3.2, student.getGpa(), 0.001);
        assertEquals("PROBATION", student.getAcademicStatus());
    }

    @Test
    void student_EdgeCases_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act
        student.setGpa(0.0); // Minimum GPA
        student.setGpa(4.0); // Maximum GPA
        student.setSemester(1); // Minimum semester
        student.setSemester(8); // Typical maximum semester

        // Assert
        assertEquals(0.0, student.getGpa(), 0.001);
        assertEquals(4.0, student.getGpa(), 0.001);
        assertEquals(1, student.getSemester());
        assertEquals(8, student.getSemester());
    }
}