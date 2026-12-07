package com.cemcelik.exception_handling.service;

import com.cemcelik.exception_handling.dto.EmployeeCreateDto;
import com.cemcelik.exception_handling.dto.EmployeeResponseDto;

public interface EmployeeService {

  EmployeeResponseDto saveEmployee(EmployeeCreateDto employeeCreateDto);

  EmployeeResponseDto findEmployeeById(Long id);

}
