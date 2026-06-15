package com.employee.management.controller;
import com.employee.management.dto.StudentResponse;
import com.employee.management.model.Student;
import com.employee.management.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class StudentController {
    private final StudentService studentService;


    @GetMapping("/students")
    public ResponseEntity<List<StudentResponse>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudent());
    }

    @PostMapping("/students")
    public ResponseEntity<String> addStudents(@RequestBody Student s1){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(s1));
    }
    @GetMapping("/students/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id){
        StudentResponse response = studentService.getStudent(id);
        if(response==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);

        //return studentService.getStudent(id).map(ResponseEntity::ok).
        //        orElseGet(()->ResponseEntity.notFound().build());
    }


    @PutMapping("/students/{id}")
    public ResponseEntity<String> updateStudents(@PathVariable Long id,@RequestBody Student s1) {
        StudentResponse s = studentService.updateStudent(id, s1);
        if (s != null) {
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Updated Successfully");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Not Found");
    }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable long id){
        boolean deleted = studentService.deleteStudent(id);
        if(deleted){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
