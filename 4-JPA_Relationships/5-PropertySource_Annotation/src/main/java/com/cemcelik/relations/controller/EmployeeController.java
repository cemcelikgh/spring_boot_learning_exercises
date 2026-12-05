package com.cemcelik.relations.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.relations.dto.EmployeeResponseDto;
import com.cemcelik.relations.service.EmployeeService;

@RestController 
public class EmployeeController {

  private final EmployeeService employeeService;

  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping("/employees") 
  public ResponseEntity<List<EmployeeResponseDto>> findAllEmployees() {
    List<EmployeeResponseDto> employees = employeeService.findAllEmployess();
    if (employees.isEmpty()) {
      ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(employeeService.findAllEmployess());
  }

}
