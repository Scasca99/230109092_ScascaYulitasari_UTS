package com.praktikum.siakad.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelCoverageTest {

    // ========== COURSE CLASS COVERAGE ==========

    @Test
    void course_ConstructorWithNullPrerequisites_ShouldHandleGracefully() {
        // Arrange & Act
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        course.setPrerequisites(null);

        // Assert
        assertNull(course.getPrerequisites());
    }

    @Test
    void course_AddPrerequisiteToNullList_ShouldInitializeList() {
        // Arrange
        Course course = new Course();
        course.setPrerequisites(null);

        // Act
        course.addPrerequisite("CS100");

        // Assert
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("CS100", course.getPrerequisites().get(0));
    }

    @Test
    void course_MultipleAddPrerequisite_ShouldMaintainOrder() {
        // Arrange
        Course course = new Course();

        // Act
        course.addPrerequisite("CS100");
        course.addPrerequisite("CS101");
        course.addPrerequisite("CS102");

        // Assert
        assertEquals(3, course.getPrerequisites().size());
        assertEquals("CS100", course.getPrerequisites().get(0));
        assertEquals("CS101", course.getPrerequisites().get(1));
        assertEquals("CS102", course.getPrerequisites().get(2));
    }

    @Test
    void course_EdgeCaseValues_ShouldHandleCorrectly() {
        // Arrange
        Course course = new Course();

        // Act - Test boundary values
        course.setCapacity(0); // Minimum capacity
        course.setEnrolledCount(0); // Minimum enrolled count
        course.setCredits(1); // Minimum credits
        course.setCredits(24); // Maximum credits (typical)

        // Assert
        assertEquals(0, course.getCapacity());
        assertEquals(0, course.getEnrolledCount());
        assertEquals(1, course.getCredits());
        assertEquals(24, course.getCredits());
    }

    @Test
    void course_WithEmptyStrings_ShouldHandleCorrectly() {
        // Arrange
        Course course = new Course();

        // Act
        course.setCourseCode("");
        course.setCourseName("");
        course.setLecturer("");

        // Assert
        assertEquals("", course.getCourseCode());
        assertEquals("", course.getCourseName());
        assertEquals("", course.getLecturer());
    }

    @Test
    void course_WithNullStrings_ShouldHandleCorrectly() {
        // Arrange
        Course course = new Course();

        // Act
        course.setCourseCode(null);
        course.setCourseName(null);
        course.setLecturer(null);

        // Assert
        assertNull(course.getCourseCode());
        assertNull(course.getCourseName());
        assertNull(course.getLecturer());
    }

    @Test
    void course_PrerequisitesOperations_ShouldWorkCorrectly() {
        // Arrange
        Course course = new Course();
        List<String> prerequisites = Arrays.asList("CS100", "MATH101", "PHY101");

        // Act
        course.setPrerequisites(prerequisites);

        // Assert
        assertEquals(3, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
        assertTrue(course.getPrerequisites().contains("MATH101"));
        assertTrue(course.getPrerequisites().contains("PHY101"));
    }

    @Test
    void course_EmptyPrerequisitesList_ShouldWorkCorrectly() {
        // Arrange
        Course course = new Course();

        // Act
        course.setPrerequisites(new ArrayList<>());

        // Assert
        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    // ========== STUDENT CLASS COVERAGE ==========

    @Test
    void student_EdgeCaseGPABoundaries_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act - Test GPA boundaries
        student.setGpa(0.0);  // Absolute minimum
        assertEquals(0.0, student.getGpa(), 0.001);

        student.setGpa(4.0);  // Absolute maximum
        assertEquals(4.0, student.getGpa(), 0.001);

        student.setGpa(2.0);  // Typical boundary for probation
        assertEquals(2.0, student.getGpa(), 0.001);

        student.setGpa(2.5);  // Typical boundary for good standing
        assertEquals(2.5, student.getGpa(), 0.001);

        student.setGpa(3.0);  // Typical boundary for excellent
        assertEquals(3.0, student.getGpa(), 0.001);
    }

    @Test
    void student_SemesterBoundaries_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act - Test semester boundaries
        student.setSemester(1);   // Minimum semester
        assertEquals(1, student.getSemester());

        student.setSemester(8);   // Typical maximum semester
        assertEquals(8, student.getSemester());

        student.setSemester(14);  // Extended semester (for repeaters)
        assertEquals(14, student.getSemester());
    }

    @Test
    void student_AcademicStatusVariations_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act - Test all possible academic statuses
        student.setAcademicStatus("ACTIVE");
        assertEquals("ACTIVE", student.getAcademicStatus());

        student.setAcademicStatus("PROBATION");
        assertEquals("PROBATION", student.getAcademicStatus());

        student.setAcademicStatus("SUSPENDED");
        assertEquals("SUSPENDED", student.getAcademicStatus());

        student.setAcademicStatus("GRADUATED");
        assertEquals("GRADUATED", student.getAcademicStatus());

        student.setAcademicStatus("DROPPED");
        assertEquals("DROPPED", student.getAcademicStatus());
    }

    @Test
    void student_EmptyAndNullFields_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act
        student.setStudentId("");
        student.setName("");
        student.setEmail("");
        student.setMajor("");
        student.setAcademicStatus("");

        // Assert
        assertEquals("", student.getStudentId());
        assertEquals("", student.getName());
        assertEquals("", student.getEmail());
        assertEquals("", student.getMajor());
        assertEquals("", student.getAcademicStatus());
    }

    @Test
    void student_NullFields_ShouldHandleCorrectly() {
        // Arrange
        Student student = new Student();

        // Act
        student.setStudentId(null);
        student.setName(null);
        student.setEmail(null);
        student.setMajor(null);
        student.setAcademicStatus(null);

        // Assert
        assertNull(student.getStudentId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getMajor());
        assertNull(student.getAcademicStatus());
    }

    @Test
    void student_ConstructorWithExtremeValues_ShouldWorkCorrectly() {
        // Act
        Student student = new Student("", "", "", "", 1, 0.0, "");

        // Assert
        assertEquals("", student.getStudentId());
        assertEquals("", student.getName());
        assertEquals("", student.getEmail());
        assertEquals("", student.getMajor());
        assertEquals(1, student.getSemester());
        assertEquals(0.0, student.getGpa(), 0.001);
        assertEquals("", student.getAcademicStatus());
    }

    // ========== ENROLLMENT CLASS COVERAGE ==========

    @Test
    void enrollment_AllStatusTypes_ShouldHandleCorrectly() {
        // Arrange
        Enrollment enrollment = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        // Act - Test all possible enrollment statuses
        enrollment.setStatus("PENDING");
        assertEquals("PENDING", enrollment.getStatus());

        enrollment.setStatus("APPROVED");
        assertEquals("APPROVED", enrollment.getStatus());

        enrollment.setStatus("REJECTED");
        assertEquals("REJECTED", enrollment.getStatus());

        enrollment.setStatus("CANCELLED");
        assertEquals("CANCELLED", enrollment.getStatus());

        enrollment.setStatus("COMPLETED");
        assertEquals("COMPLETED", enrollment.getStatus());
    }

    @Test
    void enrollment_DateTimeOperations_ShouldHandleCorrectly() {
        // Arrange
        Enrollment enrollment = new Enrollment();
        LocalDateTime past = LocalDateTime.now().minusDays(1);
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        LocalDateTime exact = LocalDateTime.of(2024, 1, 1, 10, 30);

        // Act & Assert
        enrollment.setEnrollmentDate(past);
        assertEquals(past, enrollment.getEnrollmentDate());

        enrollment.setEnrollmentDate(future);
        assertEquals(future, enrollment.getEnrollmentDate());

        enrollment.setEnrollmentDate(exact);
        assertEquals(exact, enrollment.getEnrollmentDate());
    }

    @Test
    void enrollment_EmptyAndNullFields_ShouldHandleCorrectly() {
        // Arrange
        Enrollment enrollment = new Enrollment();

        // Act
        enrollment.setEnrollmentId("");
        enrollment.setStudentId("");
        enrollment.setCourseCode("");
        enrollment.setStatus("");

        // Assert
        assertEquals("", enrollment.getEnrollmentId());
        assertEquals("", enrollment.getStudentId());
        assertEquals("", enrollment.getCourseCode());
        assertEquals("", enrollment.getStatus());
    }

    @Test
    void enrollment_NullFields_ShouldHandleCorrectly() {
        // Arrange
        Enrollment enrollment = new Enrollment();

        // Act
        enrollment.setEnrollmentId(null);
        enrollment.setStudentId(null);
        enrollment.setCourseCode(null);
        enrollment.setEnrollmentDate(null);
        enrollment.setStatus(null);

        // Assert
        assertNull(enrollment.getEnrollmentId());
        assertNull(enrollment.getStudentId());
        assertNull(enrollment.getCourseCode());
        assertNull(enrollment.getEnrollmentDate());
        assertNull(enrollment.getStatus());
    }

    @Test
    void enrollment_ConstructorWithNullValues_ShouldWorkCorrectly() {
        // Act
        Enrollment enrollment = new Enrollment(null, null, null, null, null);

        // Assert
        assertNull(enrollment.getEnrollmentId());
        assertNull(enrollment.getStudentId());
        assertNull(enrollment.getCourseCode());
        assertNull(enrollment.getEnrollmentDate());
        assertNull(enrollment.getStatus());
    }

    // ========== COURSEGRADE CLASS COVERAGE ==========

    @Test
    void courseGrade_EdgeCaseGradePoints_ShouldHandleCorrectly() {
        // Arrange
        CourseGrade courseGrade = new CourseGrade();

        // Act - Test grade point boundaries
        courseGrade.setGradePoint(0.0);   // Minimum grade point (E)
        assertEquals(0.0, courseGrade.getGradePoint(), 0.001);

        courseGrade.setGradePoint(4.0);   // Maximum grade point (A)
        assertEquals(4.0, courseGrade.getGradePoint(), 0.001);

        courseGrade.setGradePoint(1.0);   // D grade
        assertEquals(1.0, courseGrade.getGradePoint(), 0.001);

        courseGrade.setGradePoint(2.0);   // C grade
        assertEquals(2.0, courseGrade.getGradePoint(), 0.001);

        courseGrade.setGradePoint(3.0);   // B grade
        assertEquals(3.0, courseGrade.getGradePoint(), 0.001);

        courseGrade.setGradePoint(3.5);   // B+ grade
        assertEquals(3.5, courseGrade.getGradePoint(), 0.001);
    }

    @Test
    void courseGrade_CreditBoundaries_ShouldHandleCorrectly() {
        // Arrange
        CourseGrade courseGrade = new CourseGrade();

        // Act - Test credit boundaries
        courseGrade.setCredits(1);    // Minimum credits
        assertEquals(1, courseGrade.getCredits());

        courseGrade.setCredits(24);   // Maximum credits per semester
        assertEquals(24, courseGrade.getCredits());

        courseGrade.setCredits(3);    // Typical course credits
        assertEquals(3, courseGrade.getCredits());

        courseGrade.setCredits(6);    // Heavy course credits
        assertEquals(6, courseGrade.getCredits());
    }

    @Test
    void courseGrade_EmptyAndNullFields_ShouldHandleCorrectly() {
        // Arrange
        CourseGrade courseGrade = new CourseGrade();

        // Act
        courseGrade.setCourseCode("");

        // Assert
        assertEquals("", courseGrade.getCourseCode());
    }

    @Test
    void courseGrade_NullFields_ShouldHandleCorrectly() {
        // Arrange
        CourseGrade courseGrade = new CourseGrade();

        // Act
        courseGrade.setCourseCode(null);

        // Assert
        assertNull(courseGrade.getCourseCode());
    }

    @Test
    void courseGrade_ConstructorWithNullValues_ShouldWorkCorrectly() {
        // Act
        CourseGrade courseGrade = new CourseGrade(null, 0, 0.0);

        // Assert
        assertNull(courseGrade.getCourseCode());
        assertEquals(0, courseGrade.getCredits());
        assertEquals(0.0, courseGrade.getGradePoint(), 0.001);
    }

    @Test
    void courseGrade_ConstructorWithExtremeValues_ShouldWorkCorrectly() {
        // Act
        CourseGrade courseGrade = new CourseGrade("", 999, 4.0);

        // Assert
        assertEquals("", courseGrade.getCourseCode());
        assertEquals(999, courseGrade.getCredits());
        assertEquals(4.0, courseGrade.getGradePoint(), 0.001);
    }

    // ========== COMPREHENSIVE INTEGRATION TESTS ==========

    @Test
    void modelClasses_IntegrationTest_ShouldWorkTogether() {
        // Create Student
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");

        // Create Courses
        Course course1 = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        course1.addPrerequisite("CS100");

        Course course2 = new Course("CS102", "Database", 4, 25, 20, "Dr. Brown");

        // Create Enrollment
        LocalDateTime enrollmentDate = LocalDateTime.now();
        Enrollment enrollment = new Enrollment("ENR001", "ST001", "CS101",
                enrollmentDate, "APPROVED");

        // Create CourseGrade
        CourseGrade grade = new CourseGrade("CS101", 3, 4.0);

        // Assert all relationships
        assertEquals("ST001", student.getStudentId());
        assertEquals("CS101", course1.getCourseCode());
        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("CS101", grade.getCourseCode());
        assertEquals(4.0, grade.getGradePoint(), 0.001);
    }

    @Test
    void modelClasses_ToStringImplicitlyTested_ShouldNotThrowExceptions() {
        // This test ensures that toString() methods don't throw exceptions
        // even though we're not explicitly testing their output

        Student student = new Student("ST001", "John Doe", "john@email.com",
                "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        Enrollment enrollment = new Enrollment("ENR001", "ST001", "CS101",
                LocalDateTime.now(), "APPROVED");
        CourseGrade grade = new CourseGrade("CS101", 3, 4.0);

        // These calls should not throw exceptions
        assertDoesNotThrow(() -> student.toString());
        assertDoesNotThrow(() -> course.toString());
        assertDoesNotThrow(() -> enrollment.toString());
        assertDoesNotThrow(() -> grade.toString());
    }
}