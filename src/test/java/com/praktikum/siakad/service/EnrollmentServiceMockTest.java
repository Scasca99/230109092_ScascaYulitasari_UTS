package com.praktikum.siakad.service;

import com.praktikum.siakad.exception.*;
import com.praktikum.siakad.model.Course;
import com.praktikum.siakad.model.Enrollment;
import com.praktikum.siakad.model.Student;
import com.praktikum.siakad.repository.CourseRepository;
import com.praktikum.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceMockTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private GradeCalculator gradeCalculator;

    private EnrollmentService enrollmentService;

    private Student activeStudent;
    private Student suspendedStudent;
    private Course availableCourse;
    private Course fullCourse;

    @BeforeEach
    void setUp() {
        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository,
                notificationService, gradeCalculator
        );

        // Setup test data
        activeStudent = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.2, "ACTIVE");

        suspendedStudent = new Student("ST002", "Jane Smith", "jane@email.com",
                "Computer Science", 3, 1.5, "SUSPENDED");

        availableCourse = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        fullCourse = new Course("CS102", "Database", 3, 20, 20, "Dr. Brown");
    }

    @Test
    void enrollCourse_WithValidData_ShouldReturnEnrollmentAndUpdateCourse() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(availableCourse);
        when(courseRepository.isPrerequisiteMet("ST001", "CS101")).thenReturn(true);
        doNothing().when(notificationService).sendEmail(anyString(), anyString(), anyString());

        // Act
        Enrollment result = enrollmentService.enrollCourse("ST001", "CS101");

        // Assert
        assertNotNull(result);
        assertEquals("ST001", result.getStudentId());
        assertEquals("CS101", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());
        assertNotNull(result.getEnrollmentDate());

        // Verify interactions
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS101");
        verify(courseRepository).isPrerequisiteMet("ST001", "CS101");
        verify(courseRepository).update(availableCourse);
        verify(notificationService).sendEmail("john@email.com", "Enrollment Confirmation",
                "You have been enrolled in: Programming");

        // Verify course enrollment count was incremented
        assertEquals(16, availableCourse.getEnrolledCount());
    }

    @Test
    void enrollCourse_WithNonExistentStudent_ShouldThrowStudentNotFoundException() {
        // Arrange
        when(studentRepository.findById("ST999")).thenReturn(null);

        // Act & Assert
        StudentNotFoundException exception = assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.enrollCourse("ST999", "CS101"));

        assertEquals("Student not found: ST999", exception.getMessage());
        verify(studentRepository).findById("ST999");
        verifyNoInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void enrollCourse_WithSuspendedStudent_ShouldThrowEnrollmentException() {
        // Arrange
        when(studentRepository.findById("ST002")).thenReturn(suspendedStudent);

        // Act & Assert
        EnrollmentException exception = assertThrows(EnrollmentException.class,
                () -> enrollmentService.enrollCourse("ST002", "CS101"));

        assertEquals("Student is suspended", exception.getMessage());
        verify(studentRepository).findById("ST002");
        verifyNoInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void enrollCourse_WithNonExistentCourse_ShouldThrowCourseNotFoundException() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS999")).thenReturn(null);

        // Act & Assert
        CourseNotFoundException exception = assertThrows(CourseNotFoundException.class,
                () -> enrollmentService.enrollCourse("ST001", "CS999"));

        assertEquals("Course not found: CS999", exception.getMessage());
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS999");
        verifyNoMoreInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void enrollCourse_WithFullCourse_ShouldThrowCourseFullException() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS102")).thenReturn(fullCourse);

        // Act & Assert
        CourseFullException exception = assertThrows(CourseFullException.class,
                () -> enrollmentService.enrollCourse("ST001", "CS102"));

        assertEquals("Course is full", exception.getMessage());
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS102");
        verifyNoMoreInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void enrollCourse_WithUnmetPrerequisites_ShouldThrowPrerequisiteNotMetException() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(availableCourse);
        when(courseRepository.isPrerequisiteMet("ST001", "CS101")).thenReturn(false);

        // Act & Assert
        PrerequisiteNotMetException exception = assertThrows(PrerequisiteNotMetException.class,
                () -> enrollmentService.enrollCourse("ST001", "CS101"));

        assertEquals("Prerequisites not met", exception.getMessage());
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS101");
        verify(courseRepository).isPrerequisiteMet("ST001", "CS101");
        verifyNoMoreInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void validateCreditLimit_WithValidStudentAndCredits_ShouldReturnTrue() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(gradeCalculator.calculateMaxCredits(3.2)).thenReturn(24);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST001", 20);

        // Assert
        assertTrue(result);
        verify(studentRepository).findById("ST001");
        verify(gradeCalculator).calculateMaxCredits(3.2);
    }

    @Test
    void validateCreditLimit_WithExceedingCredits_ShouldReturnFalse() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(gradeCalculator.calculateMaxCredits(3.2)).thenReturn(24);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST001", 25);

        // Assert
        assertFalse(result);
        verify(studentRepository).findById("ST001");
        verify(gradeCalculator).calculateMaxCredits(3.2);
    }

    @Test
    void validateCreditLimit_WithNonExistentStudent_ShouldThrowStudentNotFoundException() {
        // Arrange
        when(studentRepository.findById("ST999")).thenReturn(null);

        // Act & Assert
        StudentNotFoundException exception = assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.validateCreditLimit("ST999", 20));

        assertEquals("Student not found", exception.getMessage());
        verify(studentRepository).findById("ST999");
        verifyNoInteractions(gradeCalculator);
    }

    @Test
    void dropCourse_WithValidData_ShouldUpdateCourseAndSendNotification() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(availableCourse);
        doNothing().when(notificationService).sendEmail(anyString(), anyString(), anyString());

        // Act
        enrollmentService.dropCourse("ST001", "CS101");

        // Assert
        assertEquals(14, availableCourse.getEnrolledCount());

        // Verify interactions
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS101");
        verify(courseRepository).update(availableCourse);
        verify(notificationService).sendEmail("john@email.com", "Course Drop Confirmation",
                "You have dropped: Programming");
    }

    @Test
    void dropCourse_WithNonExistentStudent_ShouldThrowStudentNotFoundException() {
        // Arrange
        when(studentRepository.findById("ST999")).thenReturn(null);

        // Act & Assert
        StudentNotFoundException exception = assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.dropCourse("ST999", "CS101"));

        assertEquals("Student not found", exception.getMessage());
        verify(studentRepository).findById("ST999");
        verifyNoInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void dropCourse_WithNonExistentCourse_ShouldThrowCourseNotFoundException() {
        // Arrange
        when(studentRepository.findById("ST001")).thenReturn(activeStudent);
        when(courseRepository.findByCourseCode("CS999")).thenReturn(null);

        // Act & Assert
        CourseNotFoundException exception = assertThrows(CourseNotFoundException.class,
                () -> enrollmentService.dropCourse("ST001", "CS999"));

        assertEquals("Course not found", exception.getMessage());
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS999");
        verifyNoMoreInteractions(courseRepository);
        verifyNoInteractions(notificationService);
    }

    @Test
    void enrollCourse_WithStudentOnProbation_ShouldAllowEnrollment() {
        // Arrange
        Student probationStudent = new Student("ST003", "Probation Student",
                "probation@email.com", "CS", 2, 1.9, "PROBATION");

        when(studentRepository.findById("ST003")).thenReturn(probationStudent);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(availableCourse);
        when(courseRepository.isPrerequisiteMet("ST003", "CS101")).thenReturn(true);
        doNothing().when(notificationService).sendEmail(anyString(), anyString(), anyString());

        // Act
        Enrollment result = enrollmentService.enrollCourse("ST003", "CS101");

        // Assert
        assertNotNull(result);
        assertEquals("ST003", result.getStudentId());
        verify(studentRepository).findById("ST003");
        verify(courseRepository).findByCourseCode("CS101");
    }
}