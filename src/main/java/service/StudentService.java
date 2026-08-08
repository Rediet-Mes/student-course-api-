package com.example.studentcourseapi.service;

import com.example.studentcourseapi.dto.StudentDTO;
import com.example.studentcourseapi.entity.Student;

import java.util.List;

public interface StudentService {
    Student createStudent(StudentDTO studentDTO);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student getStudentByEmail(String email);
    List<Student> getActiveStudents();
    Student updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudent(Long id);
    void deactivateStudent(Long id);
    List<Student> searchStudents(String name);
}