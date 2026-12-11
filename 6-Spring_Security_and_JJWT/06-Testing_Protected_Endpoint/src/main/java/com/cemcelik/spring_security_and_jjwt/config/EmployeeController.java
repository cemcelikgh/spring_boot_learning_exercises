package com.cemcelik.spring_security_and_jjwt.config;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.spring_security_and_jjwt.entity.Employee;
import com.cemcelik.spring_security_and_jjwt.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/employees")
@RequiredArgsConstructor
public class EmployeeController {

  private final EmployeeRepository employeeRepository;

  @GetMapping
  public ResponseEntity<List<Employee>> getAllEmployees() {
    return ResponseEntity.ok(employeeRepository.findAll());
  }

}
