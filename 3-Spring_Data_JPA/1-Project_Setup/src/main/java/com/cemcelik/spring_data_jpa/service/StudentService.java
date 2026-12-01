package com.cemcelik.spring_data_jpa.service;

import org.springframework.stereotype.Service;

import com.cemcelik.spring_data_jpa.repository.StudentRepository;

@Service 
public class StudentService {

  private final StudentRepository studentRepository;

  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

}
