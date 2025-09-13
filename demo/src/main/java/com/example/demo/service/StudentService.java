package com.example.demo.service;

import com.example.demo.dto.StudentDTO;
//这是服务类，作用是处理业务逻辑 
public interface StudentService {

    StudentDTO getStudentById(Long id);

    Long addStudent(StudentDTO studentDTO);

    public void deleteStudentById(Long id);

    Object updateStudentById(Long id, String name, String email);
}
