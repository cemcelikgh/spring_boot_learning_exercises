package com.cemcelik.exception_handling.service;

import com.cemcelik.exception_handling.dto.EmployeeResponseDto;

public interface EmployeeService {

  EmployeeResponseDto findEmployeeById(Long id);

}
