package com.cemcelik.exception_handling.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.exception_handling.dto.EmployeeResponseDto;
import com.cemcelik.exception_handling.service.EmployeeService;

@RestController 
public class EmployeeController {

  private final EmployeeService employeeService;

  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping("/employees/{id}") 
  public ResponseEntity<EmployeeResponseDto> findEmployeeById(@PathVariable Long id) {
    EmployeeResponseDto employeeResponseDto = employeeService.findEmployeeById(id);
    if (employeeResponseDto == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(employeeResponseDto);
  }
}
