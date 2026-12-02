package com.cemcelik.spring_data_jpa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cemcelik.spring_data_jpa.entity.Student;
import com.cemcelik.spring_data_jpa.repository.StudentRepository;

@Service 
public class StudentService {

  private final StudentRepository studentRepository;

  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  public Student saveStudent(Student student) {
    return studentRepository.save(student);
  }

  public List<Student> getAllStudents() {
    return studentRepository.findAll();
  }

  public Optional<Student> getStudentById(Long id) {
    return studentRepository.findById(id);
  }

  public void deleteStudentById(Long id) {
    if (studentRepository.existsById(id)) {
      studentRepository.deleteById(id);
    }
  }

  public Student updateStudentById(Long id, Student updatedStudent) {
    if (studentRepository.existsById(id)) {
      updatedStudent.setId(id);
      return studentRepository.save(updatedStudent);
    }
    return null;
  }

}
