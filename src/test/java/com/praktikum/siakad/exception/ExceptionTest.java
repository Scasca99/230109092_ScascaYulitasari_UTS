package com.praktikum.siakad.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {

    @Test
    void courseFullException_WithMessage_ShouldCreateCorrectly() {
        // Act
        CourseFullException exception = new CourseFullException("Course is full");

        // Assert
        assertEquals("Course is full", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void courseFullException_WithMessageAndCause_ShouldCreateCorrectly() {
        // Arrange
        Throwable cause = new IllegalArgumentException("Underlying cause");

        // Act
        CourseFullException exception = new CourseFullException("Course is full", cause);

        // Assert
        assertEquals("Course is full", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void courseNotFoundException_WithMessage_ShouldCreateCorrectly() {
        // Act
        CourseNotFoundException exception = new CourseNotFoundException("Course not found");

        // Assert
        assertEquals("Course not found", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void courseNotFoundException_WithMessageAndCause_ShouldCreateCorrectly() {
        // Arrange
        Throwable cause = new IllegalArgumentException("Underlying cause");

        // Act
        CourseNotFoundException exception = new CourseNotFoundException("Course not found", cause);

        // Assert
        assertEquals("Course not found", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void enrollmentException_WithMessage_ShouldCreateCorrectly() {
        // Act
        EnrollmentException exception = new EnrollmentException("Enrollment error");

        // Assert
        assertEquals("Enrollment error", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void enrollmentException_WithMessageAndCause_ShouldCreateCorrectly() {
        // Arrange
        Throwable cause = new IllegalArgumentException("Underlying cause");

        // Act
        EnrollmentException exception = new EnrollmentException("Enrollment error", cause);

        // Assert
        assertEquals("Enrollment error", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void prerequisiteNotMetException_WithMessage_ShouldCreateCorrectly() {
        // Act
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException("Prerequisites not met");

        // Assert
        assertEquals("Prerequisites not met", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void prerequisiteNotMetException_WithMessageAndCause_ShouldCreateCorrectly() {
        // Arrange
        Throwable cause = new IllegalArgumentException("Underlying cause");

        // Act
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException("Prerequisites not met", cause);

        // Assert
        assertEquals("Prerequisites not met", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void studentNotFoundException_WithMessage_ShouldCreateCorrectly() {
        // Act
        StudentNotFoundException exception = new StudentNotFoundException("Student not found");

        // Assert
        assertEquals("Student not found", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void studentNotFoundException_WithMessageAndCause_ShouldCreateCorrectly() {
        // Arrange
        Throwable cause = new IllegalArgumentException("Underlying cause");

        // Act
        StudentNotFoundException exception = new StudentNotFoundException("Student not found", cause);

        // Assert
        assertEquals("Student not found", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void exceptions_ShouldBeRuntimeExceptions() {
        // Assert
        assertTrue(new CourseFullException("test") instanceof RuntimeException);
        assertTrue(new CourseNotFoundException("test") instanceof RuntimeException);
        assertTrue(new EnrollmentException("test") instanceof RuntimeException);
        assertTrue(new PrerequisiteNotMetException("test") instanceof RuntimeException);
        assertTrue(new StudentNotFoundException("test") instanceof RuntimeException);
    }

    @Test
    void exceptions_WithDifferentMessages_ShouldStoreMessagesCorrectly() {
        // Act & Assert
        assertEquals("Custom message 1", new CourseFullException("Custom message 1").getMessage());
        assertEquals("Custom message 2", new CourseNotFoundException("Custom message 2").getMessage());
        assertEquals("Custom message 3", new EnrollmentException("Custom message 3").getMessage());
        assertEquals("Custom message 4", new PrerequisiteNotMetException("Custom message 4").getMessage());
        assertEquals("Custom message 5", new StudentNotFoundException("Custom message 5").getMessage());
    }
}