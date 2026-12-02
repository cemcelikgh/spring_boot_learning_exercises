package com.cemcelik.spring_data_jpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.spring_data_jpa.entity.Student;
import com.cemcelik.spring_data_jpa.service.StudentService;

@RequestMapping("/students") 
@RestController 
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @PostMapping 
  public Student saveStudent(@RequestBody Student student) {
    return studentService.saveStudent(student);
  }

  @GetMapping 
  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }

  @GetMapping("/{id}") 
  public Optional<Student> getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id);
  }

  @DeleteMapping("/{id}") 
  public void deleteStudentById(@PathVariable  Long id) {
    studentService.deleteStudentById(id);
  }

  @PutMapping("/{id}") 
  public Student updateStudentById(@PathVariable Long id, @RequestBody Student student) {
    return studentService.updateStudentById(id, student);
  }

}
