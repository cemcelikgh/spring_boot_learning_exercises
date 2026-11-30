package com.cemcelik.rest_api_crud_requests.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.rest_api_crud_requests.model.Student;
import com.cemcelik.rest_api_crud_requests.service.StudentService;

@RestController 
public class StudentController {

  @Autowired 
  private StudentService studentService;

  @GetMapping("/students") 
  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }

  @GetMapping("/students/{id}")
  public Student getStudentById(@PathVariable Long id) {
    return studentService.getStudentByid(id);
  }

}
