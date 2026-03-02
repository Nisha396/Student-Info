package org.demo.student.service;

import lombok.extern.slf4j.Slf4j;
import org.demo.student.model.StudentModel;
import org.demo.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String enrollStudent(StudentModel student) {
        if(student.getName() == null || student.getEmail() == null) {
            return "Student name and email cannot be null.";
        }
        StudentModel dbStudent;
        try{
            dbStudent = studentRepository.save(student);
        } catch (Exception e) {
            return "Error enrolling student: " + e.getMessage();
        }

        return "Student " + dbStudent.getName() + " with email " + dbStudent.getEmail() + " enrolled successfully!";
    }

    public List<StudentModel> getAllStudents() {
        try{
            return studentRepository.findAll();
        } catch (Exception e) {
            log.error("Error retrieving students: {}", e.getMessage());
            return List.of();
        }
    }

    public StudentModel getStudentById(long id) {
        try {
            return studentRepository.findById(id).orElse(null);
        } catch (Exception e) {
            log.error("Error retrieving student with ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public String updateStudent(long id, StudentModel student) {
        if (studentRepository.existsById(id)) {
            try{
                student.setId(id);
                studentRepository.save(student);
                return "Student with ID " + id + " updated successfully!";
            } catch (Exception e) {
                return "Error updating student: " + e.getMessage();
            }
        } else {
            return "Student with ID " + id + " not found.";
        }
    }

    public String deleteStudentById(long id) {
        if (studentRepository.existsById(id)) {
            try {
                studentRepository.deleteById(id);
                return "Student with ID " + id + " deleted successfully!";
            }
            catch (Exception e) {
                return "Error deleting student: " + e.getMessage();
            }
        } else {
            return "Student with ID " + id + " not found.";
        }
    }
}
