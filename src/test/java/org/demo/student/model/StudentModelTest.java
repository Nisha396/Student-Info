package org.demo.student.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class StudentModelTest {

    @InjectMocks
    private StudentModel studentModel;

    @Test
    public void testStudentModel() {
        studentModel.setId(1L);
        studentModel.setName("John Doe");
        studentModel.setEmail("john@abc.com");
        assert studentModel.getId() == 1L;
        assert studentModel.getName().equals("John Doe");
        assert studentModel.getEmail().equals("john@abc.com");
    }

    @Test
    public void testStudentModelToString() {
        studentModel.setId(1L);
        studentModel.setName("John Doe");
        studentModel.setEmail("john@abc.com");
        String expectedString = "StudentModel(id=1, name=John Doe, email=john@abc.com)";
        assert studentModel.toString().equals(expectedString);
    }

    @Test
    public void testStudentModelEqualsAndHashCode() {
        StudentModel student1 = new StudentModel(1L, "John Doe", "john@abc.com");
        StudentModel student2 = new StudentModel(1L, "John Doe", "john@abc.com");
        StudentModel student3 = new StudentModel(2L, "Jane Smith", "jane@abc.com");
        assert student1.equals(student2);
        assert !student1.equals(student3);
        assert student1.hashCode() == student2.hashCode();
        assert student1.hashCode() != student3.hashCode();
    }

    @Test
    public void testStudentModelWithNullValues() {
        StudentModel student = new StudentModel();
        assert student.getId() == null;
        assert student.getName() == null;
        assert student.getEmail() == null;
    }

    @Test
    public void testStudentModelConstructor() {
        StudentModel student = new StudentModel(1L, "John Doe", "john@abc.com");
        assert student.getId() == 1L;
        assert student.getName().equals("John Doe");
        assert student.getEmail().equals("john@abc.com");
    }

    @Test
    public void testStudentModelSetters() {
        StudentModel student = new StudentModel();
        student.setId(1L);
        student.setName("John Doe");
        student.setEmail("john@abc.com");
        assert student.getId() == 1L;
        assert student.getName().equals("John Doe");
        assert student.getEmail().equals("john@abc.com");
    }

    @Test
    public void testStudentModelWithEmptyValues() {
        StudentModel student = new StudentModel(1L, "", "");
        assert student.getId() == 1L;
        assert student.getName().equals("");
        assert student.getEmail().equals("");
    }

    @Test
    public void testStudentModelWithNullName() {
        StudentModel student = new StudentModel(1L, null, "john@abc.com");
        assert student.getId() == 1L;
        assert student.getName() == null;
        assert student.getEmail().equals("john@abc.com");
    }
}
