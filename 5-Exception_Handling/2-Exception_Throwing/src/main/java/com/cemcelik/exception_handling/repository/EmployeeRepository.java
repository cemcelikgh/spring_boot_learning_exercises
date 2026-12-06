package com.cemcelik.exception_handling.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cemcelik.exception_handling.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
  
}
