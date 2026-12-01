package com.cemcelik.spring_data_jpa.service;

import java.util.List;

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

}
