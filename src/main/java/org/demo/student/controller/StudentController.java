package org.demo.student.controller;

import org.demo.student.model.StudentModel;
import org.demo.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("v1/students")
    public ResponseEntity<String> createStudent(@RequestBody StudentModel student) {
        String response = studentService.enrollStudent(student);
        return ResponseEntity.ok("Student created: " + response);
    }

    @GetMapping("v1/students")
    public ResponseEntity<String> getAllStudents() {
        List<StudentModel> students = studentService.getAllStudents();
        if(students.isEmpty()) {
            return ResponseEntity.ok("No students found.");
        }
        return ResponseEntity.ok("List of all students"+ students);
    }

    @GetMapping("v1/students/{id}")
    public ResponseEntity<String> getStudentById(@PathVariable("id") long id) {
        StudentModel student = studentService.getStudentById(id);
        if(student != null) {
            return ResponseEntity.ok("Student exist with ID: " + student);
        }
        return ResponseEntity.ok("Student does not eexist");
    }

    @PutMapping("v1/students/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable("id") long id, @RequestBody StudentModel student) {
        String response = studentService.updateStudent(id, student);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("v1/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") long id) {
        String response =studentService.deleteStudentById(id);
        return ResponseEntity.ok("Student deleted with ID: " + id);
    }
}
