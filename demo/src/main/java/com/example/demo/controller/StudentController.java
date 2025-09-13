package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Response;
import com.example.demo.dto.StudentDTO;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;
    
    @GetMapping("/student/{id}")
    public Response<StudentDTO> getStudentById(@PathVariable Long id) {
        return Response.newSuccess(studentService.getStudentById(id));
    }
    @PostMapping("/student")
    public Response<StudentDTO> addStudent(@RequestBody StudentDTO studentDTO) {
        Long id = studentService.addStudent(studentDTO);
        studentDTO.setId(id);
        return Response.newSuccess(studentDTO);
    }
    @DeleteMapping("/student/{id}")
    public Response<StudentDTO> deleteStudentBy(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return Response.newSuccess(null);
    }
    @PutMapping("/student/{id}")
    public Response<Object> updateStudentById(@PathVariable Long id, @RequestParam(required = false) String name,
            @RequestParam(required = false) String email) {
        
        return Response.newSuccess(studentService.updateStudentById(id, name, email));
    }
}
