package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseBranchCoverageTest {

    @Test
    void course_AddPrerequisite_WhenPrerequisitesIsNull_ShouldInitializeList() {
        // This test covers the branch in addPrerequisite method
        // where prerequisites == null

        // Arrange
        Course course = new Course();
        course.setPrerequisites(null); // Force null prerequisites

        // Act
        course.addPrerequisite("CS100");

        // Assert - The method should initialize the list when it's null
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("CS100", course.getPrerequisites().get(0));
    }

    @Test
    void course_AddPrerequisite_WhenPrerequisitesIsNotNull_ShouldAddToExistingList() {
        // This test covers the branch in addPrerequisite method
        // where prerequisites != null

        // Arrange
        Course course = new Course();
        course.addPrerequisite("CS100"); // First addition - initializes list

        // Act
        course.addPrerequisite("CS101"); // Second addition - adds to existing list

        // Assert
        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
        assertTrue(course.getPrerequisites().contains("CS101"));
    }

    @Test
    void course_Constructor_DefaultVsParameterized_BranchCoverage() {
        // Test default constructor branch
        Course defaultCourse = new Course();
        assertNotNull(defaultCourse.getPrerequisites());
        assertTrue(defaultCourse.getPrerequisites().isEmpty());

        // Test parameterized constructor branch
        Course paramCourse = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        assertNotNull(paramCourse.getPrerequisites());
        assertTrue(paramCourse.getPrerequisites().isEmpty());
    }
}