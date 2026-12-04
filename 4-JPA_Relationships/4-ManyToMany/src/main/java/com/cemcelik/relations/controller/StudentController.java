package com.cemcelik.relations.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.StudentResponseDto;
import com.cemcelik.relations.service.StudentService;

@RestController 
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @GetMapping("/students/{id}") 
  public ResponseEntity<StudentResponseDto> findStudentById(@PathVariable Long id) {
    StudentResponseDto studentResponseDto = studentService.findStudentById(id);
    if (studentResponseDto == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(studentResponseDto);
  }

}
