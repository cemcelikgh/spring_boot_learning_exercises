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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.spring_data_jpa.dto.StudentDto;
import com.cemcelik.spring_data_jpa.dto.StudentInsertUpdateDto;
import com.cemcelik.spring_data_jpa.service.StudentService;

import jakarta.validation.Valid;

@RequestMapping("/students") 
@RestController 
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  @PostMapping 
  public StudentDto saveStudent(@Valid @RequestBody StudentInsertUpdateDto dto) {
    return studentService.saveStudent(dto);
  }

  @GetMapping 
  public List<StudentDto> getAllStudents() {
    return studentService.getAllStudents();
  }

  @GetMapping("/{id}") 
  public Optional<StudentDto> getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id);
  }

  @DeleteMapping("/{id}") 
  public void deleteStudentById(@PathVariable  Long id) {
    studentService.deleteStudentById(id);
  }

  @PutMapping("/{id}") 
  public StudentDto updateStudentById(@PathVariable Long id, @Valid @RequestBody StudentInsertUpdateDto dto) {
    return studentService.updateStudentById(id, dto);
  }

  @GetMapping("/search") 
  public List<StudentDto> findStudentByName(@RequestParam  String name) {
    return studentService.findStudentByName(name);
  }

}
