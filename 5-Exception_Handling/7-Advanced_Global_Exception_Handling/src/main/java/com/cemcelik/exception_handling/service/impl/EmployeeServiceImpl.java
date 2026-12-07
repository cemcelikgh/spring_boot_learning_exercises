package com.cemcelik.exception_handling.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.exception_handling.dto.DepartmentResponseDto;
import com.cemcelik.exception_handling.dto.EmployeeResponseDto;
import com.cemcelik.exception_handling.entity.Department;
import com.cemcelik.exception_handling.entity.Employee;
import com.cemcelik.exception_handling.exception.EmployeeNotFoundException;
import com.cemcelik.exception_handling.exception.ErrorCode;
import com.cemcelik.exception_handling.repository.EmployeeRepository;
import com.cemcelik.exception_handling.service.EmployeeService;

@Service 
public class EmployeeServiceImpl implements EmployeeService {

  private final EmployeeRepository employeeRepository;

  public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  @Override
  @Transactional(readOnly = true) 
  public EmployeeResponseDto findEmployeeById(Long id) {
    Employee employee = employeeRepository.findById(id)
      .orElseThrow(() -> new EmployeeNotFoundException(
        ErrorCode.EMPLOYEE_NOT_FOUND,
        id + " numaralı çalışan bulunamadı."
      ));
    EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
    BeanUtils.copyProperties(employee, employeeResponseDto);
    Department department = employee.getDepartment();
    if (department != null) {
    DepartmentResponseDto departmentResponseDto = new DepartmentResponseDto();
    BeanUtils.copyProperties(department, departmentResponseDto);
    employeeResponseDto.setDepartment(departmentResponseDto);
    }
    return employeeResponseDto;
  }

}
