package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.converter.StudentConverter;
import com.example.demo.dao.Student;
import com.example.demo.dao.StudentRepository;
import com.example.demo.dto.StudentDTO;

import jakarta.transaction.Transactional;

@Service
public class StudentServicelmpl implements StudentService {
    @Autowired
    private StudentRepository  studentRepository;
    
    @Override
    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found" + id));
        return StudentConverter.converterStudentDTO(student);

    }
    @Override
    public Long addStudent(StudentDTO studentDTO) {
        List<Student> studentList = studentRepository.findByEmail(studentDTO.getEmail());
        if (!studentList.isEmpty()) {
            throw new RuntimeException("Email " + studentDTO.getEmail() + "already exists");
        }
        Student student = StudentConverter.converterStudent(studentDTO);
        studentRepository.save(student);
        return student.getId();
    }
    @Override
    public void deleteStudentById(Long id) {
        studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found" + id));
        studentRepository.deleteById(id);
    }

    @Override
    @Transactional 
    public Object updateStudentById(Long id, String name, String email) {
        Student studentInDB = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found" + id));
        if (name != null&&!studentInDB.getName().equals(name)) {
            studentInDB.setName(name);
        }
        if (email != null&&!studentInDB.getEmail().equals(email)) {
            studentInDB.setEmail(email);
        }
        studentRepository.save(studentInDB);
        return StudentConverter.converterStudentDTO(studentInDB); 
    }
} 
