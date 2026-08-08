package com.example.studentcourseapi.service;

import com.example.studentcourseapi.dto.StudentDTO;
import com.example.studentcourseapi.entity.Student;
import com.example.studentcourseapi.exception.ResourceNotFoundException;
import com.example.studentcourseapi.exception.DuplicateResourceException;
import com.example.studentcourseapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ===== CREATE =====
    @Override
    public Student createStudent(StudentDTO studentDTO) {
        // Check if email already exists
        if (studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateResourceException("Student with email " + studentDTO.getEmail() + " already exists!");
        }

        // Convert DTO to Entity
        Student student = new Student();
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setEmail(studentDTO.getEmail());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setPhoneNumber(studentDTO.getPhoneNumber());
        student.setEnrollmentDate(LocalDate.now());
        student.setActive(true);

        return studentRepository.save(student);
    }

    // ===== READ =====
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + id));
    }

    @Override
    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with email: " + email));
    }

    @Override
    public List<Student> getActiveStudents() {
        return studentRepository.findByActiveTrue();
    }

    // ===== UPDATE =====
    @Override
    public Student updateStudent(Long id, StudentDTO studentDTO) {
        Student existingStudent = getStudentById(id);

        // If email is being changed, check if new email already exists
        if (!existingStudent.getEmail().equals(studentDTO.getEmail())) {
            if (studentRepository.existsByEmail(studentDTO.getEmail())) {
                throw new DuplicateResourceException("Student with email " + studentDTO.getEmail() + " already exists!");
            }
        }

        existingStudent.setFirstName(studentDTO.getFirstName());
        existingStudent.setLastName(studentDTO.getLastName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setDateOfBirth(studentDTO.getDateOfBirth());
        existingStudent.setPhoneNumber(studentDTO.getPhoneNumber());

        return studentRepository.save(existingStudent);
    }

    // ===== DELETE =====
    @Override
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    @Override
    public void deactivateStudent(Long id) {
        Student student = getStudentById(id);
        student.setActive(false);
        studentRepository.save(student);
    }

    // ===== SEARCH =====
    @Override
    public List<Student> searchStudents(String name) {
        return studentRepository.searchByName(name);
    }
}