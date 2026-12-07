package com.cemcelik.exception_handling.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.exception_handling.dto.DepartmentResponseDto;
import com.cemcelik.exception_handling.dto.EmployeeCreateDto;
import com.cemcelik.exception_handling.dto.EmployeeResponseDto;
import com.cemcelik.exception_handling.entity.Department;
import com.cemcelik.exception_handling.entity.Employee;
import com.cemcelik.exception_handling.exception.DepartmentNotFoundException;
import com.cemcelik.exception_handling.exception.EmployeeNotFoundException;
import com.cemcelik.exception_handling.exception.ErrorCode;
import com.cemcelik.exception_handling.repository.DepartmentRepository;
import com.cemcelik.exception_handling.repository.EmployeeRepository;
import com.cemcelik.exception_handling.service.EmployeeService;

@Service 
public class EmployeeServiceImpl implements EmployeeService {

  private final EmployeeRepository employeeRepository;
  private final DepartmentRepository departmentRepository;

  public EmployeeServiceImpl(
    EmployeeRepository employeeRepository,
    DepartmentRepository departmentRepository) {
    this.employeeRepository = employeeRepository;
    this.departmentRepository = departmentRepository;
  }

  @Override 
  @Transactional 
  public EmployeeResponseDto saveEmployee(EmployeeCreateDto employeeCreateDto) {
    Department department = departmentRepository.findById(employeeCreateDto.getDepartmentId())
      .orElseThrow(() -> new DepartmentNotFoundException(
        ErrorCode.DEPARTMENT_NOT_FOUND,
        employeeCreateDto.getDepartmentId() + " numaralı departman bulunamadı."
      ));
    Employee employee = new Employee(null, employeeCreateDto.getFullName(), department);
    Employee savedEmployee = employeeRepository.save(employee);
    EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
    BeanUtils.copyProperties(savedEmployee, employeeResponseDto);
    DepartmentResponseDto departmentResponseDto = new DepartmentResponseDto();
    BeanUtils.copyProperties(department, departmentResponseDto);
    employeeResponseDto.setDepartment(departmentResponseDto);
    return employeeResponseDto;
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
