package com.praktikum.siakad.service;

import com.praktikum.siakad.exception.*;
import com.praktikum.siakad.model.Course;
import com.praktikum.siakad.model.Student;
import com.praktikum.siakad.repository.CourseRepository;
import com.praktikum.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceStubTest {

    private EnrollmentService enrollmentService;
    private StubStudentRepository stubStudentRepository;
    private StubCourseRepository stubCourseRepository;
    private StubNotificationService stubNotificationService;
    private StubGradeCalculator stubGradeCalculator;

    @BeforeEach
    void setUp() {
        stubStudentRepository = new StubStudentRepository();
        stubCourseRepository = new StubCourseRepository();
        stubNotificationService = new StubNotificationService();
        stubGradeCalculator = new StubGradeCalculator();

        enrollmentService = new EnrollmentService(
                stubStudentRepository,
                stubCourseRepository,
                stubNotificationService,
                stubGradeCalculator
        );
    }

    @Test
    void validateCreditLimit_WithHighGPA_ShouldReturnTrueFor24Credits() {
        // Arrange
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        stubStudentRepository.setStudentToReturn(student);
        stubGradeCalculator.setMaxCreditsToReturn(24);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST001", 20);

        // Assert
        assertTrue(result);
    }

    @Test
    void validateCreditLimit_WithLowGPA_ShouldReturnFalseForExceedingCredits() {
        // Arrange
        Student student = new Student("ST002", "Jane Smith", "jane@email.com",
                "Computer Science", 3, 1.8, "ACTIVE");
        stubStudentRepository.setStudentToReturn(student);
        stubGradeCalculator.setMaxCreditsToReturn(15);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST002", 18);

        // Assert
        assertFalse(result);
    }

    @Test
    void validateCreditLimit_WithExactMaxCredits_ShouldReturnTrue() {
        // Arrange
        Student student = new Student("ST003", "Bob Wilson", "bob@email.com",
                "Computer Science", 3, 2.7, "ACTIVE");
        stubStudentRepository.setStudentToReturn(student);
        stubGradeCalculator.setMaxCreditsToReturn(21);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST003", 21);

        // Assert
        assertTrue(result);
    }

    @Test
    void validateCreditLimit_WithStudentNotFound_ShouldThrowException() {
        // Arrange
        stubStudentRepository.setStudentToReturn(null);

        // Act & Assert
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.validateCreditLimit("ST999", 20));
    }

    @Test
    void dropCourse_WithValidData_ShouldDecreaseEnrollmentCount() {
        // Arrange
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 10, "Dr. Smith");

        stubStudentRepository.setStudentToReturn(student);
        stubCourseRepository.setCourseToReturn(course);

        // Act
        enrollmentService.dropCourse("ST001", "CS101");

        // Assert
        assertEquals(9, course.getEnrolledCount());
        assertTrue(stubNotificationService.isEmailSent());
    }

    @Test
    void dropCourse_WithStudentNotFound_ShouldThrowException() {
        // Arrange
        stubStudentRepository.setStudentToReturn(null);

        // Act & Assert
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.dropCourse("ST999", "CS101"));
    }

    @Test
    void dropCourse_WithCourseNotFound_ShouldThrowException() {
        // Arrange
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        stubStudentRepository.setStudentToReturn(student);
        stubCourseRepository.setCourseToReturn(null);

        // Act & Assert
        assertThrows(CourseNotFoundException.class,
                () -> enrollmentService.dropCourse("ST001", "CS999"));
    }

    // Stub implementations
    private static class StubStudentRepository implements StudentRepository {
        private Student studentToReturn;

        public void setStudentToReturn(Student student) {
            this.studentToReturn = student;
        }

        @Override
        public Student findById(String studentId) {
            return studentToReturn;
        }

        @Override
        public void update(Student student) {
            // Do nothing for stub
        }

        @Override
        public List<Course> getCompletedCourses(String studentId) {
            return Arrays.asList();
        }
    }

    private static class StubCourseRepository implements CourseRepository {
        private Course courseToReturn;

        public void setCourseToReturn(Course course) {
            this.courseToReturn = course;
        }

        @Override
        public Course findByCourseCode(String courseCode) {
            return courseToReturn;
        }

        @Override
        public void update(Course course) {
            // Do nothing for stub
        }

        @Override
        public boolean isPrerequisiteMet(String studentId, String courseCode) {
            return true;
        }
    }

    private static class StubNotificationService implements NotificationService {
        private boolean emailSent = false;

        public boolean isEmailSent() {
            return emailSent;
        }

        @Override
        public void sendEmail(String email, String subject, String message) {
            emailSent = true;
        }

        @Override
        public void sendSMS(String phone, String message) {
            // Do nothing for stub
        }
    }

    private static class StubGradeCalculator extends GradeCalculator {
        private int maxCreditsToReturn;

        public void setMaxCreditsToReturn(int maxCredits) {
            this.maxCreditsToReturn = maxCredits;
        }

        @Override
        public int calculateMaxCredits(double gpa) {
            return maxCreditsToReturn;
        }
    }
}