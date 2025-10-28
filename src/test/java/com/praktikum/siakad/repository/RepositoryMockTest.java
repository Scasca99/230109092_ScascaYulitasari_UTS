package com.praktikum.siakad.repository;

import com.praktikum.siakad.model.Course;
import com.praktikum.siakad.model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RepositoryMockTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Test
    void studentRepository_FindById_ShouldReturnStudent() {
        // Arrange
        Student expectedStudent = new Student("ST001", "John Doe", "john@email.com",
                "CS", 3, 3.5, "ACTIVE");
        when(studentRepository.findById("ST001")).thenReturn(expectedStudent);

        // Act
        Student result = studentRepository.findById("ST001");

        // Assert
        assertNotNull(result);
        assertEquals("ST001", result.getStudentId());
        assertEquals("John Doe", result.getName());
        verify(studentRepository).findById("ST001");
    }

    @Test
    void studentRepository_FindById_ShouldReturnNullForNonExistentStudent() {
        // Arrange
        when(studentRepository.findById("ST999")).thenReturn(null);

        // Act
        Student result = studentRepository.findById("ST999");

        // Assert
        assertNull(result);
        verify(studentRepository).findById("ST999");
    }

    @Test
    void studentRepository_Update_ShouldBeCalled() {
        // Arrange
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "CS", 3, 3.5, "ACTIVE");
        doNothing().when(studentRepository).update(student);

        // Act
        studentRepository.update(student);

        // Assert
        verify(studentRepository).update(student);
    }

    @Test
    void studentRepository_GetCompletedCourses_ShouldReturnCourseList() {
        // Arrange
        List<Course> expectedCourses = Arrays.asList(
                new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith"),
                new Course("CS102", "Database", 4, 25, 20, "Dr. Brown")
        );
        when(studentRepository.getCompletedCourses("ST001")).thenReturn(expectedCourses);

        // Act
        List<Course> result = studentRepository.getCompletedCourses("ST001");

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("CS101", result.get(0).getCourseCode());
        assertEquals("CS102", result.get(1).getCourseCode());
        verify(studentRepository).getCompletedCourses("ST001");
    }

    @Test
    void courseRepository_FindByCourseCode_ShouldReturnCourse() {
        // Arrange
        Course expectedCourse = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        when(courseRepository.findByCourseCode("CS101")).thenReturn(expectedCourse);

        // Act
        Course result = courseRepository.findByCourseCode("CS101");

        // Assert
        assertNotNull(result);
        assertEquals("CS101", result.getCourseCode());
        assertEquals("Programming", result.getCourseName());
        verify(courseRepository).findByCourseCode("CS101");
    }

    @Test
    void courseRepository_FindByCourseCode_ShouldReturnNullForNonExistentCourse() {
        // Arrange
        when(courseRepository.findByCourseCode("CS999")).thenReturn(null);

        // Act
        Course result = courseRepository.findByCourseCode("CS999");

        // Assert
        assertNull(result);
        verify(courseRepository).findByCourseCode("CS999");
    }

    @Test
    void courseRepository_Update_ShouldBeCalled() {
        // Arrange
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");
        doNothing().when(courseRepository).update(course);

        // Act
        courseRepository.update(course);

        // Assert
        verify(courseRepository).update(course);
    }

    @Test
    void courseRepository_IsPrerequisiteMet_ShouldReturnBoolean() {
        // Arrange
        when(courseRepository.isPrerequisiteMet("ST001", "CS101")).thenReturn(true);
        when(courseRepository.isPrerequisiteMet("ST002", "CS101")).thenReturn(false);

        // Act & Assert
        assertTrue(courseRepository.isPrerequisiteMet("ST001", "CS101"));
        assertFalse(courseRepository.isPrerequisiteMet("ST002", "CS101"));

        verify(courseRepository).isPrerequisiteMet("ST001", "CS101");
        verify(courseRepository).isPrerequisiteMet("ST002", "CS101");
    }
}