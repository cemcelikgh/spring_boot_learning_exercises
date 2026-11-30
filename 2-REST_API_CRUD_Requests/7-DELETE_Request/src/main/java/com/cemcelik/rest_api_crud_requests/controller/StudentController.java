package com.cemcelik.rest_api_crud_requests.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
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

  @GetMapping("/students/student")
  public List<Student> getStudentByNamaAndSurname(
    @RequestParam(required = false) String name,
    @RequestParam(required = false) String surname) {

    if (name == null && surname == null) {
      return null;
    }

    return studentService.getStudentsByNameAndSurname(name, surname);

  }

  @PostMapping("/students")
  public Student addStudent(@RequestBody Student student) {
    return studentService.addStudent(student);
  }

  @PutMapping("/students/{id}")
  public Student updateStudent(
    @PathVariable Long id,
    @RequestBody Student student) {

    student.setId(id);
    return studentService.updateStudent(student);

  }

  @DeleteMapping("/students/{id}")
  public boolean deleteStudentById(@PathVariable Long id) {
    return studentService.deleteStudentById(id);
  }

}
