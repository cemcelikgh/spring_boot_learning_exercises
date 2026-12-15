package com.cemcelik.spring_security_and_jjwt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.spring_security_and_jjwt.dto.EmployeeResponse;
import com.cemcelik.spring_security_and_jjwt.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeService {

  private final EmployeeRepository employeeRepository;

  public List<EmployeeResponse> getAllEmployees() {

    return employeeRepository.findAll()
        .stream()
        .map(employee -> new EmployeeResponse(
            employee.getId(),
            employee.getFullName(),
            employee.getDepartment() != null
                ? employee.getDepartment().getName()
                : null))
        .toList();
  }
}
