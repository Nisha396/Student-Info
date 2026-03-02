package org.demo.student.service;

import org.demo.student.model.StudentModel;
import org.demo.student.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testEnrollStudent() {
        StudentModel student = new StudentModel(1L, "John Doe", "john@abc.com");
        when(studentRepository.save(any(StudentModel.class))).thenReturn(new StudentModel(1L,
                "John Doe", "john@abc.com"));
        String response = studentService.enrollStudent(new StudentModel(null, "John Doe", "john@abc.com"));
        assert response.contains("John Doe");
    }

    @Test
    void testEnrollStudentWithNullName() {
        StudentModel student = new StudentModel(1L, null, "john@abc.com");
        String response = studentService.enrollStudent(student);
        assert response.equals("Student name and email cannot be null.");
    }

    @Test
    void testEnrollStudentWithNullEmail() {
        StudentModel student = new StudentModel(1L, "John Doe", null);
        String response = studentService.enrollStudent(student);
        assert response.equals("Student name and email cannot be null.");
    }

    @Test
    void testEnrollStudentWithException() {
        StudentModel student = new StudentModel(1L, "John Doe", "john@abc.com");
        when(studentRepository.save(any(StudentModel.class))).thenThrow(new RuntimeException("Database error"));
        String response = studentService.enrollStudent(student);
        assert response.contains("Error enrolling student: Database error");
    }

    @Test
    void testGetAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(new StudentModel(1L, "John Doe", "john@abc.com")));
        List<StudentModel> students = studentService.getAllStudents();
        assert students.size() == 1;
        assert students.get(0).getName().equals("John Doe");
    }

    @Test
    void testGetAllStudentsWithException() {
        when(studentRepository.findAll()).thenThrow(new RuntimeException("Database error"));
        List<StudentModel> students = studentService.getAllStudents();
        assert students.isEmpty();
        }

     @Test
    void testGetStudentById() {
         long studentId = 1L;
         StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
         when(studentRepository.findById(studentId)).thenReturn(java.util.Optional.of(student));
         StudentModel result = studentService.getStudentById(studentId);
         assert result != null;
         assert result.getName().equals("John Doe");
     }

     @Test
    void testGetStudentByIdWithException() {
        long studentId = 1L;
        when(studentRepository.findById(studentId)).thenThrow(new RuntimeException("Database error"));
        StudentModel result = studentService.getStudentById(studentId);
        assert result == null;
        }

     @Test
    void testUpdateStudent() {
         long studentId = 1L;
         StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
         when(studentRepository.existsById(studentId)).thenReturn(true);
         when(studentRepository.save(any(StudentModel.class))).thenReturn(student);
         String response = studentService.updateStudent(studentId, student);
         assert response.contains("updated successfully");
     }

     @Test
    void testUpdateStudentNotFound() {
         long studentId = 1L;
         StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
         when(studentRepository.existsById(studentId)).thenReturn(false);
         String response = studentService.updateStudent(studentId, student);
         assert response.contains("not found");
     }

     @Test
    void testUpdateStudentWithException() {
         long studentId = 1L;
         StudentModel student = new StudentModel(studentId, "John Doe", "john@abc.com");
         when(studentRepository.existsById(studentId)).thenReturn(true);
         when(studentRepository.save(any(StudentModel.class))).thenThrow(new RuntimeException("Database error"));
         String response = studentService.updateStudent(studentId, student);
         assert response.contains("Error updating student: Database error");
     }

     @Test
    void testDeleteStudentById() {
         long studentId = 1L;
         when(studentRepository.existsById(studentId)).thenReturn(true);
         String response = studentService.deleteStudentById(studentId);
         assert response.contains("deleted successfully");
     }

     @Test
    void testDeleteStudentByIdNotFound() {
         long studentId = 1L;
         when(studentRepository.existsById(studentId)).thenReturn(false);
         String response = studentService.deleteStudentById(studentId);
         assert response.contains("not found");
     }

     @Test
    void testDeleteStudentByIdWithException() {
         long studentId = 1L;
         when(studentRepository.existsById(studentId)).thenReturn(true);
         doThrow(new RuntimeException("Database error")).when(studentRepository).deleteById(studentId);
         String response = studentService.deleteStudentById(studentId);
         assert response.contains("Error deleting student: Database error");
     }
}
