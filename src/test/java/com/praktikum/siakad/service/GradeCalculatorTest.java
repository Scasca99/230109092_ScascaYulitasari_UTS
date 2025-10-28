package com.praktikum.siakad.service;

import com.praktikum.siakad.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private GradeCalculator gradeCalculator;

    @BeforeEach
    void setUp() {
        gradeCalculator = new GradeCalculator();
    }

    // Test calculateGPA method
    @Test
    void calculateGPA_WithValidGrades_ShouldReturnCorrectGPA() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("CS102", 4, 3.0),
                new CourseGrade("CS103", 2, 2.0)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        double expected = ((4.0 * 3) + (3.0 * 4) + (2.0 * 2)) / (3 + 4 + 2);
        expected = Math.round(expected * 100.0) / 100.0;
        assertEquals(expected, result, 0.001);
    }

    @Test
    void calculateGPA_WithEmptyList_ShouldReturnZero() {
        // Arrange
        List<CourseGrade> grades = new ArrayList<>();

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void calculateGPA_WithNullList_ShouldReturnZero() {
        // Act
        double result = gradeCalculator.calculateGPA(null);

        // Assert
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void calculateGPA_WithInvalidGradePointBelowZero_ShouldThrowException() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, -1.0)
        );

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateGPA(grades));
        assertTrue(exception.getMessage().contains("Invalid grade point"));
    }

    @Test
    void calculateGPA_WithInvalidGradePointAboveFour_ShouldThrowException() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.5)
        );

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateGPA(grades));
        assertTrue(exception.getMessage().contains("Invalid grade point"));
    }

    @Test
    void calculateGPA_WithSingleCourse_ShouldReturnCorrectValue() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 3.5)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(3.5, result, 0.001);
    }

    @Test
    void calculateGPA_WithZeroCredits_ShouldReturnZero() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 0, 4.0),
                new CourseGrade("CS102", 0, 3.0)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void calculateGPA_ShouldRoundToTwoDecimalPlaces() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 3.33),
                new CourseGrade("CS102", 3, 3.33)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(3.33, result, 0.001);
    }

    @Test
    void calculateGPA_WithMixedValidGrades_ShouldCalculateCorrectly() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 4, 4.0), // A
                new CourseGrade("CS102", 3, 0.0), // E
                new CourseGrade("CS103", 2, 2.0)  // C
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        double expected = ((4.0 * 4) + (0.0 * 3) + (2.0 * 2)) / (4 + 3 + 2);
        expected = Math.round(expected * 100.0) / 100.0;
        assertEquals(expected, result, 0.001);
    }

    // Test determineAcademicStatus method
    @ParameterizedTest
    @CsvSource({
            "1, 2.0, ACTIVE",
            "1, 1.9, PROBATION",
            "2, 2.0, ACTIVE",
            "2, 1.99, PROBATION",
            "3, 2.25, ACTIVE",
            "3, 2.24, PROBATION",
            "3, 1.99, SUSPENDED",
            "4, 2.25, ACTIVE",
            "4, 2.0, PROBATION",
            "4, 1.9, SUSPENDED",
            "5, 2.5, ACTIVE",
            "5, 2.49, PROBATION",
            "5, 1.99, SUSPENDED",
            "6, 2.5, ACTIVE",
            "6, 2.0, PROBATION",
            "6, 1.9, SUSPENDED",
            "8, 3.0, ACTIVE",
            "8, 2.0, PROBATION",
            "8, 1.5, SUSPENDED"
    })
    void determineAcademicStatus_WithValidInputs_ShouldReturnCorrectStatus(int semester, double gpa, String expectedStatus) {
        // Act
        String result = gradeCalculator.determineAcademicStatus(gpa, semester);

        // Assert
        assertEquals(expectedStatus, result);
    }

    @Test
    void determineAcademicStatus_WithInvalidGPABelowZero_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(-1.0, 1));
        assertEquals("GPA must be between 0 and 4.0", exception.getMessage());
    }

    @Test
    void determineAcademicStatus_WithInvalidGPAAboveFour_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(4.1, 1));
        assertEquals("GPA must be between 0 and 4.0", exception.getMessage());
    }

    @Test
    void determineAcademicStatus_WithInvalidSemesterZero_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(3.0, 0));
        assertEquals("Semester must be positive", exception.getMessage());
    }

    @Test
    void determineAcademicStatus_WithInvalidSemesterNegative_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.determineAcademicStatus(3.0, -1));
        assertEquals("Semester must be positive", exception.getMessage());
    }

    // Test calculateMaxCredits method
    @ParameterizedTest
    @CsvSource({
            "4.0, 24",
            "3.5, 24",
            "3.0, 24",
            "2.99, 21",
            "2.75, 21",
            "2.5, 21",
            "2.49, 18",
            "2.25, 18",
            "2.0, 18",
            "1.99, 15",
            "1.5, 15",
            "0.0, 15"
    })
    void calculateMaxCredits_WithValidGPA_ShouldReturnCorrectCredits(double gpa, int expectedCredits) {
        // Act
        int result = gradeCalculator.calculateMaxCredits(gpa);

        // Assert
        assertEquals(expectedCredits, result);
    }

    @Test
    void calculateMaxCredits_WithInvalidGPABelowZero_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateMaxCredits(-0.1));
        assertEquals("GPA must be between 0 and 4.0", exception.getMessage());
    }

    @Test
    void calculateMaxCredits_WithInvalidGPAAboveFour_ShouldThrowException() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> gradeCalculator.calculateMaxCredits(4.1));
        assertEquals("GPA must be between 0 and 4.0", exception.getMessage());
    }

    @Test
    void calculateMaxCredits_WithBoundaryValues_ShouldReturnCorrectCredits() {
        // Test boundary values
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.0));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.99));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.5));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.49));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.0));
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.99));
    }

    @Test
    void calculateMaxCredits_WithPerfectScore_ShouldReturnMaxCredits() {
        // Act
        int result = gradeCalculator.calculateMaxCredits(4.0);

        // Assert
        assertEquals(24, result);
    }

    @Test
    void calculateMaxCredits_WithMinimumScore_ShouldReturnMinCredits() {
        // Act
        int result = gradeCalculator.calculateMaxCredits(0.0);

        // Assert
        assertEquals(15, result);
    }

    // Edge case tests for GPA calculation
    @Test
    void calculateGPA_WithAllPerfectScores_ShouldReturnFour() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("CS102", 4, 4.0),
                new CourseGrade("CS103", 2, 4.0)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(4.0, result, 0.001);
    }

    @Test
    void calculateGPA_WithAllFailedScores_ShouldReturnZero() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 0.0),
                new CourseGrade("CS102", 4, 0.0),
                new CourseGrade("CS103", 2, 0.0)
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        assertEquals(0.0, result, 0.001);
    }

    @Test
    void calculateGPA_WithDifferentCreditWeights_ShouldCalculateWeightedAverage() {
        // Arrange
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 1, 4.0), // 4 points
                new CourseGrade("CS102", 5, 2.0)  // 10 points
        );

        // Act
        double result = gradeCalculator.calculateGPA(grades);

        // Assert
        double expected = (4.0 * 1 + 2.0 * 5) / (1 + 5);
        expected = Math.round(expected * 100.0) / 100.0;
        assertEquals(expected, result, 0.001);
    }

    // Additional boundary tests for academic status
    @Test
    void determineAcademicStatus_WithBoundarySemesterTwo_ShouldApplyCorrectRules() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.0, 2));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.99, 2));
    }

    @Test
    void determineAcademicStatus_WithBoundarySemesterFour_ShouldApplyCorrectRules() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.25, 4));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.24, 4));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.0, 4));
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.99, 4));
    }

    @Test
    void determineAcademicStatus_WithBoundarySemesterFive_ShouldApplyCorrectRules() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 5));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.49, 5));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.0, 5));
        assertEquals("SUSPENDED", gradeCalculator.determineAcademicStatus(1.99, 5));
    }
}