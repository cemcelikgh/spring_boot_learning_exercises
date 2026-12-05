package com.cemcelik.relations.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.cemcelik.relations.dto.DepartmentResponseDto;
import com.cemcelik.relations.dto.EmployeeResponseDto;
import com.cemcelik.relations.entity.Department;
import com.cemcelik.relations.entity.Employee;
import com.cemcelik.relations.repository.EmployeeRepository;

@Service 
public class EmployeeServiceImpl implements  com.cemcelik.relations.service.EmployeeService {

  private final EmployeeRepository employeeRepository;

  public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  @Override
  public List<EmployeeResponseDto> findAllEmployess() {
    List<EmployeeResponseDto> employeeResponseDtos = new ArrayList<>();
    List<Employee> employees = employeeRepository.findAll();
    for (Employee employee : employees) {
      EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
      BeanUtils.copyProperties(employee, employeeResponseDto);
      Department department = employee.getDepartment();
      if (department != null) {
        DepartmentResponseDto departmentResponseDto = new DepartmentResponseDto();
        BeanUtils.copyProperties(department, departmentResponseDto);
        employeeResponseDto.setDepartment(departmentResponseDto);
      }
      employeeResponseDtos.add(employeeResponseDto);
    }
    return employeeResponseDtos;
  }

}
