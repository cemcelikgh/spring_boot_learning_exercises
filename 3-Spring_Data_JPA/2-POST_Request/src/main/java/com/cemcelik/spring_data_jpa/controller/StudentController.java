package com.cemcelik.spring_data_jpa.controller;

import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.spring_data_jpa.service.StudentService;

@RestController 
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

}
