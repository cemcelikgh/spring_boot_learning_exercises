package com.cemcelik.exception_handling.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cemcelik.exception_handling.dto.EmployeeCreateDto;
import com.cemcelik.exception_handling.dto.EmployeeResponseDto;
import com.cemcelik.exception_handling.service.EmployeeService;

import jakarta.validation.Valid;

@RequestMapping("/employees") 
@RestController 
public class EmployeeController {

  private final EmployeeService employeeService;

  public EmployeeController(EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @PostMapping 
  public ResponseEntity<EmployeeResponseDto> saveEmployee(@Valid  @RequestBody EmployeeCreateDto employeeCreateDto) {
    EmployeeResponseDto employeeResponseDto = employeeService.saveEmployee(employeeCreateDto);
    return ResponseEntity
      .status(HttpStatus.CREATED)
      .body(employeeResponseDto);
  }

  @GetMapping("/{id}") 
  public ResponseEntity<EmployeeResponseDto> findEmployeeById(@PathVariable Long id) {
    EmployeeResponseDto employeeResponseDto = employeeService.findEmployeeById(id);
    return ResponseEntity.ok(employeeResponseDto);
  }

}
