package org.demo.student.repository;

import org.demo.student.model.StudentModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    private StudentModel student1;
    private StudentModel student2;
    private StudentModel student3;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
        student1 = new StudentModel(null, "John Doe", "john@example.com");
        student2 = new StudentModel(null, "Jane Smith", "jane@example.com");
        student3 = new StudentModel(null, "Bob Wilson", "bob@example.com");
    }

    @Test
    void testSaveStudent() {
        StudentModel savedStudent = studentRepository.save(student1);
        assertNotNull(savedStudent.getId());
        assertEquals("John Doe", savedStudent.getName());
        assertEquals("john@example.com", savedStudent.getEmail());
    }

    @Test
    void testSaveMultipleStudents() {
        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);
        long count = studentRepository.count();
        assertEquals(3, count);
    }

    @Test
    void testSaveStudentWithNullEmail() {
        StudentModel studentWithoutEmail = new StudentModel(null, "Alice Johnson", null);
        StudentModel savedStudent = studentRepository.save(studentWithoutEmail);
        assertNotNull(savedStudent.getId());
        assertEquals("Alice Johnson", savedStudent.getName());
        assertNull(savedStudent.getEmail());
    }

    @Test
    void testUpdateStudent() {
        StudentModel savedStudent = studentRepository.save(student1);
        savedStudent.setEmail("newemail@example.com");
        savedStudent.setName("John Updated");
        StudentModel updatedStudent = studentRepository.save(savedStudent);
        assertEquals("John Updated", updatedStudent.getName());
        assertEquals("newemail@example.com", updatedStudent.getEmail());
    }

    @Test
    void testFindStudentById() {
        StudentModel savedStudent = studentRepository.save(student1);
        Optional<StudentModel> foundStudent = studentRepository.findById(savedStudent.getId());
        assertTrue(foundStudent.isPresent());
        assertEquals("John Doe", foundStudent.get().getName());
        assertEquals("john@example.com", foundStudent.get().getEmail());
    }

    @Test
    void testFindStudentByIdNotFound() {
        Optional<StudentModel> foundStudent = studentRepository.findById(999L);
        assertFalse(foundStudent.isPresent());
        assertTrue(foundStudent.isEmpty());
    }

    @Test
    void testFindAllStudents() {
        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);
        List<StudentModel> allStudents = studentRepository.findAll();
        assertEquals(3, allStudents.size());
    }

    @Test
    void testFindAllStudentsEmptyRepository() {
        List<StudentModel> allStudents = studentRepository.findAll();
        assertTrue(allStudents.isEmpty());
        assertEquals(0, allStudents.size());
    }

    @Test
    void testFindAllStudentsContainsCorrectData() {
        studentRepository.save(student1);
        studentRepository.save(student2);
        List<StudentModel> allStudents = studentRepository.findAll();
        assertTrue(allStudents.stream().anyMatch(s -> s.getName().equals("John Doe")));
        assertTrue(allStudents.stream().anyMatch(s -> s.getName().equals("Jane Smith")));
    }

    @Test
    void testDeleteStudentById() {
        StudentModel savedStudent = studentRepository.save(student1);
        Long studentId = savedStudent.getId();
        studentRepository.deleteById(studentId);
        Optional<StudentModel> deletedStudent = studentRepository.findById(studentId);
        assertFalse(deletedStudent.isPresent());
    }

    @Test
    void testDeleteStudentByIdNonExistent() {
        assertDoesNotThrow(() -> studentRepository.deleteById(999L));
    }

    @Test
    void testCountStudents() {
        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);
        long count = studentRepository.count();
        assertEquals(3, count);
    }

    @Test
    void testCountStudentsEmptyRepository() {
        long count = studentRepository.count();
        assertEquals(0, count);
    }

    @Test
    void testCountStudentsAfterDelete() {
        StudentModel savedStudent = studentRepository.save(student1);
        assertEquals(1, studentRepository.count());
        studentRepository.deleteById(savedStudent.getId());
        assertEquals(0, studentRepository.count());
    }

    @Test
    void testExistsById() {
        StudentModel savedStudent = studentRepository.save(student1);
        boolean exists = studentRepository.existsById(savedStudent.getId());
        assertTrue(exists);
    }

    @Test
    void testExistsByIdNotFound() {
        boolean exists = studentRepository.existsById(999L);
        assertFalse(exists);
    }

    @Test
    void testExistsByIdAfterDelete() {
        StudentModel savedStudent = studentRepository.save(student1);
        assertTrue(studentRepository.existsById(savedStudent.getId()));
        studentRepository.deleteById(savedStudent.getId());
        assertFalse(studentRepository.existsById(savedStudent.getId()));
    }



}
