package org.demo.student.controller;


import org.demo.student.model.StudentModel;
import org.demo.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @Test
    void testCreateStudent() {
        StudentModel student = new StudentModel(1L, "John Doe", "john@abc.com");
        when(studentService.enrollStudent(student)).thenReturn("Student John Doe with email " + student.getEmail() + " enrolled successfully!");
        String response = studentController.createStudent(student).getBody();
        assert response != null;
        assert response.contains("John Doe");
    }

    @Test
    void testGetStudentById() {
        long studentId = 1L;
        StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
        when(studentService.getStudentById(studentId)).thenReturn(student);
        String response = studentController.getStudentById(studentId).getBody();
        assert response != null;
        assert response.contains("John Doe");
    }

    @Test
    void testGetAllStudents() {
       when(studentService.getAllStudents()).thenReturn(List.of(new StudentModel(1L, "John Doe",
               "john@abc.com")));
       String response = studentController.getAllStudents().getBody();
       assert response != null;
       assert response.contains("John Doe");
    }

    @Test
    void testUpdateStudent() {
        long studentId = 1L;
        StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
        when(studentService.updateStudent(studentId, student)).thenReturn("Student with ID " + studentId + " updated successfully!");
        String response = studentController.updateStudent(studentId, student).getBody();
        assert response != null;
        assert response.contains("updated successfully");
    }

    @Test
    void testDeleteStudent() {
        long studentId = 1L;
        when(studentService.deleteStudentById(studentId)).thenReturn("Student with ID " + studentId + " deleted successfully!");
        String response = studentController.deleteStudent(studentId).getBody();
        assert response != null;
        assertEquals("Student deleted with ID: " + studentId, response);
    }
}
